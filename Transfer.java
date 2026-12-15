package app.alphabreeze.browser;
import java.net.*;import java.io.*;
class Transfer {
 volatile long bytes,total=-1,eta=-1;volatile boolean stop,busy;volatile String validator="",error="",uri="";String url,name,id,agent;File file;
 void fetch(String cookie,Runnable save)throws Exception{
 long offset=file.length();if(offset>0&&offset==total){bytes=offset;return;}
 URL src=new URL(url);for(int redirects=0;redirects<8;redirects++){
 HttpURLConnection c=(HttpURLConnection)src.openConnection();try{c.setConnectTimeout(15000);c.setReadTimeout(15000);c.setInstanceFollowRedirects(false);c.setRequestProperty("Accept-Encoding","identity");c.setRequestProperty("User-Agent",agent);if(cookie!=null&&redirects==0)c.setRequestProperty("Cookie",cookie);
 if(offset>0){c.setRequestProperty("Range","bytes="+offset+"-");if(!validator.isEmpty())c.setRequestProperty("If-Range",validator);}
 int status=c.getResponseCode();if(status>=300&&status<400){URL next=new URL(src,c.getHeaderField("Location"));if(!next.getProtocol().equals("https")&&!(src.getProtocol().equals("http")&&next.getProtocol().equals("http")))throw new IOException();src=next;continue;}
 if(status!=200&&status!=206)throw new IOException("HTTP "+status);String tag=c.getHeaderField("ETag");if(tag==null||tag.startsWith("W/"))tag=c.getHeaderField("Last-Modified");if(tag==null)tag="";
 long size=c.getContentLengthLong();if(status==206){String range=c.getHeaderField("Content-Range");if(range==null||!range.startsWith("bytes "+offset+"-")||(!validator.isEmpty()&&!tag.isEmpty()&&!validator.equals(tag)))throw new IOException("Range");size=Long.parseLong(range.substring(range.indexOf('/')+1));}else offset=0;
 try(InputStream in=c.getInputStream();FileOutputStream out=new FileOutputStream(file,offset>0)){bytes=offset;total=size;validator=tag;save.run();long start=System.nanoTime();byte[] b=new byte[65536];int n;while(!stop&&(n=in.read(b))!=-1){out.write(b,0,n);bytes+=n;long elapsed=System.nanoTime()-start;if(total>0&&bytes>offset&&elapsed>200000000)eta=(long)Math.ceil((total-bytes)*(elapsed/1e9)/(bytes-offset));}if(!stop&&total>=0&&bytes!=total)throw new IOException("Incomplete");if(!stop)total=bytes;}return;
 }finally{c.disconnect();}}
 throw new IOException("Redirects");}
}
