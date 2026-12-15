package app.alphabreeze.browser;
import java.util.*;
class Core {
 static String[] names={"Google","DuckDuckGo","Bing","Brave"}, urls={"https://www.google.com/search?q=","https://duckduckgo.com/?q=","https://www.bing.com/search?q=","https://search.brave.com/search?q="};
 static String address(String s,int i){s=s.trim();if(s.isEmpty())return "";if(s.matches("(?i)https?://[^\\s/]+.*"))return s;if(s.matches("[^\\s/:]+\\.[^\\s/:]+(:\\d+)?([/?#].*)?"))return "https://"+s;try{return urls[i]+java.net.URLEncoder.encode(s,"UTF-8");}catch(Exception e){throw new RuntimeException(e);}}
 static void record(List<String> h,String u,boolean secret){if(secret||u==null||!u.startsWith("http"))return;h.remove(u);h.add(0,u);if(h.size()>300)h.remove(300);}
 static boolean expired(long last,long now,int amount,int unit){if(amount<=0)return false;Calendar c=Calendar.getInstance();c.setTimeInMillis(last);c.add(new int[]{Calendar.DATE,Calendar.WEEK_OF_YEAR,Calendar.MONTH,Calendar.YEAR}[unit],amount);return c.getTimeInMillis()<=now;}
 static boolean matches(String name,String q){return name.toLowerCase(Locale.ROOT).contains(q.trim().toLowerCase(Locale.ROOT));}
 static void move(List<Integer> a,int from,int to){Integer id=a.remove(from);a.add(to,id);}
}
