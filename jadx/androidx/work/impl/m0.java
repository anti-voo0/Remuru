package androidx.work.impl;

import kotlin.Metadata;

/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b/\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0006R\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0006R\u0014\u0010!\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0006R\u0014\u0010#\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0006R\u0014\u0010%\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0006R\u0014\u0010'\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0006R\u001a\u0010*\u001a\u00020\u00048\u0006X\u0086T¢\u0006\f\n\u0004\b(\u0010\u0006\u0012\u0004\b)\u0010\u0003R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u0006R\u0014\u0010.\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u0006R\u0014\u00100\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u0006R\u0014\u00102\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010\u0006¨\u00063"}, d2 = {"Landroidx/work/impl/m0;", "", "<init>", "()V", "", "b", "I", "VERSION_1", "c", "VERSION_2", "d", "VERSION_3", "e", "VERSION_4", "f", "VERSION_5", "g", "VERSION_6", "h", "VERSION_7", "i", "VERSION_8", "j", "VERSION_9", "k", "VERSION_10", "l", "VERSION_11", "m", "VERSION_12", "n", "VERSION_13", "o", "VERSION_14", "p", "VERSION_15", "q", "VERSION_16", "r", "VERSION_17", "s", "a", "VERSION_18", "t", "VERSION_19", "u", "VERSION_20", "v", "VERSION_21", "w", "VERSION_22", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m0 f65455a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f65456b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f65457c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f65458d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f65459e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f65460f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f65461g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f65462h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f65463i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f65464j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f65465k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f65466l = 11;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f65467m = 12;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f65468n = 13;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f65469o = 14;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f65470p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f65471q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f65472r = 17;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f65473s = 18;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f65474t = 19;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f65475u = 20;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f65476v = 21;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f65477w = 22;

    private m0() {
    }

    public static /* synthetic */ void a() {
    }
}