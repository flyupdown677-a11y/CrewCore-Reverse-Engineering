package a;

import android.content.Context;
import android.content.SharedPreferences;
import dev.crewcore.v3.DiscordKeysSession$Store;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements s.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f410b;

    public /* synthetic */ r1(int i2, Object obj) {
        this.f409a = i2;
        this.f410b = obj;
    }

    public LinkedHashMap a() {
        Object dVar;
        List<String> list = q5.f379c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
        for (String str : list) {
            try {
                dVar = ((SharedPreferences) this.f410b).getString(str, null);
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            String str2 = (String) (dVar instanceof i.d ? null : dVar);
            if (str2 != null) {
                linkedHashMap.put(str, str2);
            }
        }
        return linkedHashMap;
    }

    @Override // s.p
    public Object b(Object obj, Object obj2) {
        Object dVar;
        ((h1) obj).getClass();
        long jLongValue = ((Number) obj2).longValue();
        i.f fVar = j1.f235a;
        Context context = ((s1) this.f410b).f430a;
        t.e.e(context, "context");
        DiscordKeysSession$Store discordKeysSession$Store = (DiscordKeysSession$Store) j1.f235a.a();
        if (discordKeysSession$Store != null) {
            try {
                dVar = Boolean.valueOf(discordKeysSession$Store.save(context, null, jLongValue));
            } catch (Throwable th) {
                dVar = new i.d(th);
            }
            Object obj3 = Boolean.FALSE;
            if (dVar instanceof i.d) {
                dVar = obj3;
            }
        }
        return i.h.f1461a;
    }

    public String c(String str) {
        Object obj = ((LinkedHashMap) this.f410b).get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public void d(Map map) {
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.f410b).edit();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                editorEdit.remove(str);
            } else {
                editorEdit.putString(str, str2);
            }
        }
        editorEdit.apply();
    }

    public String toString() {
        switch (this.f409a) {
            case 1:
                return "Members(<redacted>)";
            case 2:
            default:
                return super.toString();
            case 3:
                return "AudienceAllowlist(<redacted>)";
        }
    }

    public r1(Context context) {
        this.f409a = 2;
        t.e.e(context, "context");
        this.f410b = context.getSharedPreferences("crewcore.v3.prefs", 0);
    }
}
