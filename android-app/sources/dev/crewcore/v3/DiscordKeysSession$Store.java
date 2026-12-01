package dev.crewcore.v3;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface DiscordKeysSession$Store {
    void clear(Context context);

    String load(Context context, long j2);

    boolean present(Context context);

    boolean save(Context context, String str, long j2);
}
