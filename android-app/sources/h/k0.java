package h;

import dev.crewcore.modloader.v3.R;

/* JADX INFO: loaded from: classes.dex */
public enum k0 {
    VOICE_A(R.raw.guide_voice_a, 0.13f),
    VOICE_E(R.raw.guide_voice_e, 0.13f),
    VOICE_I(R.raw.guide_voice_i, 0.12f),
    VOICE_O(R.raw.guide_voice_o, 0.13f),
    VOICE_U(R.raw.guide_voice_u, 0.14f),
    POP(R.raw.guide_pop, 0.16f),
    HOP(R.raw.guide_hop, 0.18f),
    LAND(R.raw.guide_land, 0.26f),
    SUCCESS(R.raw.guide_success, 0.28f),
    APPEAR(R.raw.guide_appear, 0.26f);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1159b;

    k0(int i2, float f2) {
        this.f1158a = i2;
        this.f1159b = f2;
    }
}
