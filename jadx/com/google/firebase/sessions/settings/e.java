package com.google.firebase.sessions.settings;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JL\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b&\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/google/firebase/sessions/settings/e;", "", "", "sessionEnabled", "", "sessionSamplingRate", "", "sessionRestartTimeout", "cacheDuration", "", "cacheUpdatedTime", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "a", "()Ljava/lang/Boolean;", "b", "()Ljava/lang/Double;", "c", "()Ljava/lang/Integer;", "d", "e", "()Ljava/lang/Long;", "f", "(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)Lcom/google/firebase/sessions/settings/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "j", "Ljava/lang/Double;", "l", "Ljava/lang/Integer;", "k", "h", "Ljava/lang/Long;", "i", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final Boolean f90375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final Double f90376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final Integer f90377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final Integer f90378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private final Long f90379e;

    public e(@m Boolean bool, @m Double d10, @m Integer num, @m Integer num2, @m Long l10) {
        this.f90375a = bool;
        this.f90376b = d10;
        this.f90377c = num;
        this.f90378d = num2;
        this.f90379e = l10;
    }

    public static e g(e eVar, Boolean bool, Double d10, Integer num, Integer num2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = eVar.f90375a;
        }
        if ((i10 & 2) != 0) {
            d10 = eVar.f90376b;
        }
        if ((i10 & 4) != 0) {
            num = eVar.f90377c;
        }
        if ((i10 & 8) != 0) {
            num2 = eVar.f90378d;
        }
        if ((i10 & 16) != 0) {
            l10 = eVar.f90379e;
        }
        Long l11 = l10;
        eVar.getClass();
        Integer num3 = num;
        return new e(bool, d10, num3, num2, l11);
    }

    @m
    public final Boolean a() {
        return this.f90375a;
    }

    @m
    public final Double b() {
        return this.f90376b;
    }

    @m
    public final Integer c() {
        return this.f90377c;
    }

    @m
    public final Integer d() {
        return this.f90378d;
    }

    @m
    public final Long e() {
        return this.f90379e;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.g(this.f90375a, eVar.f90375a) && Intrinsics.g(this.f90376b, eVar.f90376b) && Intrinsics.g(this.f90377c, eVar.f90377c) && Intrinsics.g(this.f90378d, eVar.f90378d) && Intrinsics.g(this.f90379e, eVar.f90379e);
    }

    @l
    public final e f(@m Boolean bool, @m Double d10, @m Integer num, @m Integer num2, @m Long l10) {
        return new e(bool, d10, num, num2, l10);
    }

    @m
    public final Integer h() {
        return this.f90378d;
    }

    public int hashCode() {
        Boolean bool = this.f90375a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d10 = this.f90376b;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        Integer num = this.f90377c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f90378d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.f90379e;
        return iHashCode4 + (l10 != null ? l10.hashCode() : 0);
    }

    @m
    public final Long i() {
        return this.f90379e;
    }

    @m
    public final Boolean j() {
        return this.f90375a;
    }

    @m
    public final Integer k() {
        return this.f90377c;
    }

    @m
    public final Double l() {
        return this.f90376b;
    }

    @l
    public String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f90375a + ", sessionSamplingRate=" + this.f90376b + ", sessionRestartTimeout=" + this.f90377c + ", cacheDuration=" + this.f90378d + ", cacheUpdatedTime=" + this.f90379e + ')';
    }
}