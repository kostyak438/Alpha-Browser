# Privacy in Alpha Browser 1.0

Alpha does not include an analytics or advertising SDK. It uses the Android WebView installed on your device. WebView, websites, your selected search provider and network operators have their own data practices. This is not a VPN or an anonymity service.

## What stays on the device

Regular mode stores up to 300 recently visited URLs, normal tab URLs and groups, bookmarks, shortcuts, preferences, wallpaper and download records. WebView stores site data, including cookies and local storage. Tab preview images are in memory. Clearing history removes the Alpha history list, not open tabs, cookies, saved shortcuts, downloads or WebView data. Reopening a tab can record its URL again.

Private mode uses a separate WebView data directory and skips Alpha history and tab restoration. Old private site files are scheduled for deletion on the next private launch, **not immediately on exit**. Private settings, saved bookmarks, downloads, file names and unfinished download URLs can persist. Links shared or copied leave Alpha. Downloads are saved to the public Download/Alpha Browser folder. Clearing app storage removes local app data but may leave public files. Delete those separately.

## Network requests

- Websites receive requests when you visit them. Searches are sent to your selected search engine. HTTP sites and HTTP downloads are not encrypted.
- Normal-mode shortcuts request icons from Google's favicon service, which receives the shortcut hostname and your IP address. Private mode skips these requests.
- Downloads contact the file server and may use the site's cookies for authentication. Downloads can follow redirects.
- Pressing **Check for updates** requests the latest public release records from api.github.com, including beta releases. Version comparison happens locally. GitHub receives normal connection data such as IP and user agent. The app does not automatically install anything.
- Reports posted to public GitHub issues are public. Remove personal information before submitting.
