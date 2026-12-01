package a;

import java.io.Closeable;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Socket f332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerSocket f334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f335d;

    public o0(ServerSocket serverSocket, c0 c0Var) {
        this.f334c = serverSocket;
        this.f335d = c0Var;
        this.f333b = serverSocket.getLocalPort();
    }

    public final String a() {
        Object dVar;
        Object dVar2;
        c0 c0Var = this.f335d;
        long jNanoTime = System.nanoTime() + 280000000000L;
        while (true) {
            long jNanoTime2 = (jNanoTime - System.nanoTime()) / 1000000;
            if (jNanoTime2 <= 0) {
                break;
            }
            ServerSocket serverSocket = this.f334c;
            if (jNanoTime2 > 2147483647L) {
                jNanoTime2 = 2147483647L;
            }
            int i2 = (int) jNanoTime2;
            if (i2 < 1) {
                i2 = 1;
            }
            try {
                serverSocket.setSoTimeout(i2);
                dVar = serverSocket.accept();
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            if (dVar instanceof i.d) {
                dVar = null;
            }
            Socket socket = (Socket) dVar;
            if (socket == null) {
                break;
            }
            try {
                dVar2 = c0.a(c0Var, socket);
            } catch (Throwable th2) {
                dVar2 = new i.d(th2);
            }
            String str = (String) (dVar2 instanceof i.d ? null : dVar2);
            String strB = c1.b(str);
            boolean zI = false;
            if (strB != null) {
                int iO = y.i.o(strB, '?', 0, 6);
                if (iO >= 0) {
                    strB = strB.substring(0, iO);
                    t.e.d(strB, "substring(...)");
                }
                zI = y.r.i(strB, "/callback", true);
            }
            if (zI) {
                this.f332a = socket;
                return str;
            }
            try {
                c0.b(c0Var, socket, "404 Not Found", ("<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\"><meta name=\"color-scheme\" content=\"dark\"><meta name=\"theme-color\" content=\"#080B12\"><meta name=\"referrer\" content=\"no-referrer\"><title>CrewCore</title><script>try{history.replaceState(null,'','/callback/complete');}catch(e){}</script><style>:root{--bg:#080B12;--card:#111821;--line:#253140;--ink:#F4F6FA;--dim:#AAB2C0;--mute:#798392;--ok:#4DCE72;--pri:#4D8CFF;--warn:#F2B84B;--pri-ink:#8FB4FF;color-scheme:only dark}*{box-sizing:border-box}html{font-size:100%}body{margin:0;background:var(--bg);color:var(--ink);font:1rem/1.5 system-ui,-apple-system,Roboto,'Segoe UI',sans-serif;min-height:100vh;min-height:100dvh;display:flex;align-items:center;justify-content:center;padding:calc(20px + env(safe-area-inset-top)) calc(16px + env(safe-area-inset-right)) calc(20px + env(safe-area-inset-bottom)) calc(16px + env(safe-area-inset-left))}.card{width:100%;max-width:26rem;background:var(--card);border:1px solid var(--line);border-radius:22px;padding:1rem;animation:rise .22s cubic-bezier(.2,0,0,1)}.brand{display:flex;align-items:center;gap:.6rem;color:var(--mute);font-size:.8rem;letter-spacing:.10em;text-transform:uppercase;font-weight:500}.mark{width:2.3em;height:2.3em;border-radius:.7em;display:grid;place-items:center;background:#4D8CFF29;color:var(--pri-ink);font-weight:600;font-size:.8rem;letter-spacing:0}.seal{width:3.6rem;height:3.6rem;border-radius:50%;display:grid;place-items:center;margin:1.25rem auto 0;background:#4DCE720F;border:1px solid #4DCE7257}.seal svg{width:1.75rem;height:1.75rem;stroke:var(--ok);stroke-width:2.6;fill:none;stroke-linecap:round;stroke-linejoin:round;stroke-dasharray:32;stroke-dashoffset:0;animation:draw .4s .1s backwards ease-out}.bad .seal{background:#F2B84B0F;border-color:#F2B84B57}.bad .seal svg{stroke:var(--warn);animation:none}h1{margin:.9rem 0 0;font-size:1.35rem;font-weight:600;text-align:center;letter-spacing:-.01em}.who{margin:.35rem 0 0;text-align:center;font-size:1.05rem;font-weight:600;color:var(--ink);overflow-wrap:anywhere}.next{margin:1.1rem 0 0;text-align:center;font-size:.95rem;color:var(--dim)}.next strong{color:var(--ink);font-weight:600}.foot{margin:1rem 0 0;text-align:center;font-size:.82rem;color:var(--dim)}.sr{position:absolute;width:1px;height:1px;margin:-1px;padding:0;overflow:hidden;clip-path:inset(50%);white-space:nowrap}@keyframes rise{from{opacity:0;transform:translateY(10px)}to{opacity:1;transform:none}}@keyframes draw{from{stroke-dashoffset:32}}@media(max-height:26rem){.card{padding:1rem 1.15rem}.seal{width:2.6rem;height:2.6rem;margin-top:.7rem}.seal svg{width:1.3rem;height:1.3rem}h1{margin-top:.55rem;font-size:1.2rem}.next{margin-top:.7rem}.foot{margin-top:.55rem}}@media(prefers-reduced-motion:reduce){*{animation:none!important}}</style></head><body><main class=\"card\"><div class=\"brand\"><span class=\"mark\" aria-hidden=\"true\">CC</span><span>CrewCore sign-in</span></div>") + "<h1>Nothing here</h1><p class=\"next\">This address belongs to CrewCore on this phone, but it is not the sign-in page.</p><p class=\"foot\">If you were signing in, go back to <strong>CrewCore</strong> and check whether it finished.</p></main></body></html>");
            } catch (Throwable unused) {
            }
            socket.close();
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            Socket socket = this.f332a;
            if (socket != null) {
                socket.close();
            }
        } catch (Throwable unused) {
        }
        try {
            this.f334c.close();
        } catch (Throwable unused2) {
        }
    }
}
