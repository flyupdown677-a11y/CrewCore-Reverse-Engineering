package a;

import android.app.LocaleManager;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.LocaleList;
import dev.crewcore.v3.LauncherActivity;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c0 f61a = new c0();

    public static final String a(c0 c0Var, Socket socket) throws IOException {
        int i2;
        c0Var.getClass();
        byte[] bArr = new byte[8192];
        InputStream inputStream = socket.getInputStream();
        socket.setSoTimeout(2000);
        int i3 = 0;
        while (i3 < 8192 && (i2 = inputStream.read(bArr, i3, 8192 - i3)) > 0) {
            if (i3 == 0) {
                socket.setSoTimeout(10000);
            }
            i3 += i2;
            Charset charset = StandardCharsets.ISO_8859_1;
            t.e.d(charset, "ISO_8859_1");
            String str = new String(bArr, 0, i3, charset);
            if (y.i.j(str, "\r\n\r\n", false) || y.i.j(str, "\n\n", false)) {
                break;
            }
        }
        if (i3 == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.ISO_8859_1;
        t.e.d(charset2, "ISO_8859_1");
        return new String(bArr, 0, i3, charset2);
    }

    public static final void b(c0 c0Var, Socket socket, String str, String str2) throws IOException {
        c0Var.getClass();
        Charset charset = StandardCharsets.UTF_8;
        t.e.d(charset, "UTF_8");
        byte[] bytes = str2.getBytes(charset);
        t.e.d(bytes, "getBytes(...)");
        String str3 = "HTTP/1.1 " + str + "\r\nContent-Type: text/html; charset=utf-8\r\nCache-Control: no-store\r\nPragma: no-cache\r\nReferrer-Policy: no-referrer\r\nX-Content-Type-Options: nosniff\r\nContent-Length: " + bytes.length + "\r\nConnection: close\r\n\r\n";
        OutputStream outputStream = socket.getOutputStream();
        Charset charset2 = StandardCharsets.ISO_8859_1;
        t.e.d(charset2, "ISO_8859_1");
        byte[] bytes2 = str3.getBytes(charset2);
        t.e.d(bytes2, "getBytes(...)");
        outputStream.write(bytes2);
        outputStream.write(bytes);
        outputStream.flush();
    }

    public static h4 c(String str) {
        String lowerCase;
        if (str != null) {
            String strI = y.i.I(str, '-', str);
            Locale locale = Locale.ROOT;
            t.e.d(locale, "ROOT");
            lowerCase = strI.toLowerCase(locale);
            t.e.d(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (t.e.a(lowerCase, "pt")) {
            return h4.f197e;
        }
        return t.e.a(lowerCase, "en") ? h4.f196d : h4.f195c;
    }

    public static h4 e(LauncherActivity launcherActivity) {
        LocaleList applicationLocales;
        if (Build.VERSION.SDK_INT < 33) {
            return c(launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0).getString("ui.language", null));
        }
        LocaleManager localeManagerA = h2.a(launcherActivity.getSystemService(h2.k()));
        h4 h4Var = h4.f195c;
        if (localeManagerA == null || (applicationLocales = localeManagerA.getApplicationLocales()) == null || applicationLocales.isEmpty()) {
            return h4Var;
        }
        Locale locale = applicationLocales.get(0);
        return c(locale != null ? locale.toLanguageTag() : null);
    }

    public static t1 f(LauncherActivity launcherActivity) {
        Object dVar;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            SharedPreferences sharedPreferences = launcherActivity.getSharedPreferences("crewcore.v3.prefs", 0);
            String string2 = sharedPreferences.getString("link.displayName", null);
            if (string2 != null && (string = sharedPreferences.getString("link.shortId", null)) != null) {
                long j2 = sharedPreferences.getLong("link.expiresAt", 0L);
                if (j2 > 0 && j2 > jCurrentTimeMillis) {
                    dVar = new t1(string2, string, j2);
                    return (t1) (dVar instanceof i.d ? null : dVar);
                }
            }
            return null;
        } catch (Throwable th) {
            dVar = new i.d(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public z1 d(String str) throws Throwable {
        HttpsURLConnection httpsURLConnection;
        z1 z1Var;
        t.e.e(str, "url");
        ?? r1 = 0;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
                t.e.c(uRLConnectionOpenConnection, "null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
                httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setInstanceFollowRedirects(false);
                httpsURLConnection.setConnectTimeout(20000);
                httpsURLConnection.setReadTimeout(40000);
                httpsURLConnection.setRequestProperty("Accept", "application/json, text/html;q=0.5");
                try {
                    int responseCode = httpsURLConnection.getResponseCode();
                    if (responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308) {
                        z1Var = new z1(httpsURLConnection.getHeaderField("Location"), null, true);
                    } else if (200 > responseCode || responseCode >= 300) {
                        z1Var = new z1(null, null, true);
                    } else {
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        try {
                            t.e.b(inputStream);
                            byte[] bArr = new byte[16384];
                            int i2 = 0;
                            while (i2 < 16384) {
                                int i3 = inputStream.read(bArr, i2, 16384 - i2);
                                if (i3 <= 0) {
                                    break;
                                }
                                i2 += i3;
                            }
                            Charset charset = StandardCharsets.UTF_8;
                            t.e.d(charset, "UTF_8");
                            String str2 = new String(bArr, 0, i2, charset);
                            inputStream.close();
                            z1Var = new z1(null, str2, true);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                b.b.f(inputStream, th);
                                throw th2;
                            }
                        }
                    }
                } catch (IOException unused) {
                    z1Var = new z1(null, null, false);
                    if (httpsURLConnection != null) {
                    }
                    return z1Var;
                } catch (RuntimeException unused2) {
                    z1Var = new z1(null, null, false);
                    if (httpsURLConnection != null) {
                    }
                    return z1Var;
                }
            } catch (Throwable th3) {
                th = th3;
                r1 = str;
                if (r1 != 0) {
                    try {
                        r1.disconnect();
                    } catch (Throwable unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
            httpsURLConnection = null;
        } catch (RuntimeException unused5) {
            httpsURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            if (r1 != 0) {
                r1.disconnect();
            }
            throw th;
        }
        try {
            httpsURLConnection.disconnect();
        } catch (Throwable unused6) {
        }
        return z1Var;
    }
}
