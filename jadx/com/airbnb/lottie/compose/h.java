package com.airbnb.lottie.compose;

import androidx.camera.core.impl.r3;
import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LottieClipSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\t\u0007\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H ¢\u0006\u0004\b\t\u0010\b\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/airbnb/lottie/compose/h;", "", "<init>", "()V", "Lcom/airbnb/lottie/k;", "composition", "", "b", "(Lcom/airbnb/lottie/k;)F", "a", "c", "d", "Lcom/airbnb/lottie/compose/h$a;", "Lcom/airbnb/lottie/compose/h$b;", "Lcom/airbnb/lottie/compose/h$c;", "Lcom/airbnb/lottie/compose/h$d;", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@y0(parameters = 0)
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f70147a = 0;

    /* JADX INFO: compiled from: LottieClipSpec.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010\u0013R\u0016\u0010$\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001f¨\u0006%"}, d2 = {"Lcom/airbnb/lottie/compose/h$a;", "Lcom/airbnb/lottie/compose/h;", "", "min", "max", "", "maxInclusive", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)V", "Lcom/airbnb/lottie/k;", "composition", "", "b", "(Lcom/airbnb/lottie/k;)F", "a", "c", "()Ljava/lang/Integer;", "d", "e", "()Z", "f", "(Ljava/lang/Integer;Ljava/lang/Integer;Z)Lcom/airbnb/lottie/compose/h$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "j", "h", "Z", "i", "actualMaxFrame", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a extends h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f70148f = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final Integer f70149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final Integer f70150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f70151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final Integer f70152e;

        public a() {
            this(null, null, false, 7, null);
        }

        public static a g(a aVar, Integer num, Integer num2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = aVar.f70149b;
            }
            if ((i10 & 2) != 0) {
                num2 = aVar.f70150c;
            }
            if ((i10 & 4) != 0) {
                z10 = aVar.f70151d;
            }
            aVar.getClass();
            return new a(num, num2, z10);
        }

        @Override // com.airbnb.lottie.compose.h
        public float a(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            if (this.f70152e == null) {
                return 1.0f;
            }
            return RangesKt.H(r0.intValue() / composition.f(), 0.0f, 1.0f);
        }

        @Override // com.airbnb.lottie.compose.h
        public float b(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            if (this.f70149b == null) {
                return 0.0f;
            }
            return RangesKt.H(r0.intValue() / composition.f(), 0.0f, 1.0f);
        }

        @qd.m
        public final Integer c() {
            return this.f70149b;
        }

        @qd.m
        public final Integer d() {
            return this.f70150c;
        }

        public final boolean e() {
            return this.f70151d;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f70149b, aVar.f70149b) && Intrinsics.g(this.f70150c, aVar.f70150c) && this.f70151d == aVar.f70151d;
        }

        @qd.l
        public final a f(@qd.m Integer num, @qd.m Integer num2, boolean z10) {
            return new a(num, num2, z10);
        }

        @qd.m
        public final Integer h() {
            return this.f70150c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            Integer num = this.f70149b;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.f70150c;
            int iHashCode2 = (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
            boolean z10 = this.f70151d;
            ?? r12 = z10;
            if (z10) {
                r12 = 1;
            }
            return iHashCode2 + r12;
        }

        public final boolean i() {
            return this.f70151d;
        }

        @qd.m
        public final Integer j() {
            return this.f70149b;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Frame(min=");
            sb2.append(this.f70149b);
            sb2.append(", max=");
            sb2.append(this.f70150c);
            sb2.append(", maxInclusive=");
            return r3.a(sb2, this.f70151d, ')');
        }

        public /* synthetic */ a(Integer num, Integer num2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? true : z10);
        }

        public a(@qd.m Integer num, @qd.m Integer num2, boolean z10) {
            super(null);
            this.f70149b = num;
            this.f70150c = num2;
            this.f70151d = z10;
            if (num2 == null) {
                num2 = null;
            } else if (!z10) {
                num2 = Integer.valueOf(num2.intValue() - 1);
            }
            this.f70152e = num2;
        }
    }

    /* JADX INFO: compiled from: LottieClipSpec.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/airbnb/lottie/compose/h$b;", "Lcom/airbnb/lottie/compose/h;", "", "marker", "<init>", "(Ljava/lang/String;)V", "Lcom/airbnb/lottie/k;", "composition", "", "b", "(Lcom/airbnb/lottie/k;)F", "a", "c", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)Lcom/airbnb/lottie/compose/h$b;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class b extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f70153c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f70154b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@qd.l String marker) {
            super(null);
            Intrinsics.p(marker, "marker");
            this.f70154b = marker;
        }

        public static /* synthetic */ b e(b bVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bVar.f70154b;
            }
            return bVar.d(str);
        }

        @Override // com.airbnb.lottie.compose.h
        public float a(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            com.airbnb.lottie.model.h hVarL = composition.l(this.f70154b);
            if (hVarL == null) {
                return 1.0f;
            }
            return RangesKt.H((hVarL.f70535b + hVarL.f70536c) / composition.f(), 0.0f, 1.0f);
        }

        @Override // com.airbnb.lottie.compose.h
        public float b(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            com.airbnb.lottie.model.h hVarL = composition.l(this.f70154b);
            return RangesKt.H((hVarL != null ? hVarL.f70535b : 0.0f) / composition.f(), 0.0f, 1.0f);
        }

        @qd.l
        public final String c() {
            return this.f70154b;
        }

        @qd.l
        public final b d(@qd.l String marker) {
            Intrinsics.p(marker, "marker");
            return new b(marker);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.g(this.f70154b, ((b) obj).f70154b);
        }

        @qd.l
        public final String f() {
            return this.f70154b;
        }

        public int hashCode() {
            return this.f70154b.hashCode();
        }

        @qd.l
        public String toString() {
            return bc.a(new StringBuilder("Marker(marker="), this.f70154b, ')');
        }
    }

    /* JADX INFO: compiled from: LottieClipSpec.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b \u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Lcom/airbnb/lottie/compose/h$c;", "Lcom/airbnb/lottie/compose/h;", "", "min", "max", "", "maxInclusive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/airbnb/lottie/k;", "composition", "", "b", "(Lcom/airbnb/lottie/k;)F", "a", "c", "()Ljava/lang/String;", "d", "e", "()Z", "f", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/airbnb/lottie/compose/h$c;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "h", "Z", "i", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class c extends h {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f70155e = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final String f70156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final String f70157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f70158d;

        public c() {
            this(null, null, false, 7, null);
        }

        public static c g(c cVar, String str, String str2, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f70156b;
            }
            if ((i10 & 2) != 0) {
                str2 = cVar.f70157c;
            }
            if ((i10 & 4) != 0) {
                z10 = cVar.f70158d;
            }
            cVar.getClass();
            return new c(str, str2, z10);
        }

        @Override // com.airbnb.lottie.compose.h
        public float a(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            String str = this.f70157c;
            if (str == null) {
                return 1.0f;
            }
            int i10 = this.f70158d ? 0 : -1;
            com.airbnb.lottie.model.h hVarL = composition.l(str);
            return RangesKt.H((hVarL != null ? hVarL.f70535b + i10 : 0.0f) / composition.f(), 0.0f, 1.0f);
        }

        @Override // com.airbnb.lottie.compose.h
        public float b(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            String str = this.f70156b;
            if (str == null) {
                return 0.0f;
            }
            com.airbnb.lottie.model.h hVarL = composition.l(str);
            return RangesKt.H((hVarL != null ? hVarL.f70535b : 0.0f) / composition.f(), 0.0f, 1.0f);
        }

        @qd.m
        public final String c() {
            return this.f70156b;
        }

        @qd.m
        public final String d() {
            return this.f70157c;
        }

        public final boolean e() {
            return this.f70158d;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f70156b, cVar.f70156b) && Intrinsics.g(this.f70157c, cVar.f70157c) && this.f70158d == cVar.f70158d;
        }

        @qd.l
        public final c f(@qd.m String str, @qd.m String str2, boolean z10) {
            return new c(str, str2, z10);
        }

        @qd.m
        public final String h() {
            return this.f70157c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            String str = this.f70156b;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f70157c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z10 = this.f70158d;
            ?? r12 = z10;
            if (z10) {
                r12 = 1;
            }
            return iHashCode2 + r12;
        }

        public final boolean i() {
            return this.f70158d;
        }

        @qd.m
        public final String j() {
            return this.f70156b;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Markers(min=");
            sb2.append(this.f70156b);
            sb2.append(", max=");
            sb2.append(this.f70157c);
            sb2.append(", maxInclusive=");
            return r3.a(sb2, this.f70158d, ')');
        }

        public /* synthetic */ c(String str, String str2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? true : z10);
        }

        public c(@qd.m String str, @qd.m String str2, boolean z10) {
            super(null);
            this.f70156b = str;
            this.f70157c = str2;
            this.f70158d = z10;
        }
    }

    /* JADX INFO: compiled from: LottieClipSpec.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/airbnb/lottie/compose/h$d;", "Lcom/airbnb/lottie/compose/h;", "", "min", "max", "<init>", "(FF)V", "Lcom/airbnb/lottie/k;", "composition", "b", "(Lcom/airbnb/lottie/k;)F", "a", "c", "()F", "d", "e", "(FF)Lcom/airbnb/lottie/compose/h$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "h", "g", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class d extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f70159d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f70160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f70161c;

        /* JADX WARN: Illegal instructions before constructor call */
        public d() {
            float f10 = 0.0f;
            this(f10, f10, 3, null);
        }

        public static d f(d dVar, float f10, float f11, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = dVar.f70160b;
            }
            if ((i10 & 2) != 0) {
                f11 = dVar.f70161c;
            }
            dVar.getClass();
            return new d(f10, f11);
        }

        @Override // com.airbnb.lottie.compose.h
        public float a(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            return this.f70161c;
        }

        @Override // com.airbnb.lottie.compose.h
        public float b(@qd.l com.airbnb.lottie.k composition) {
            Intrinsics.p(composition, "composition");
            return this.f70160b;
        }

        public final float c() {
            return this.f70160b;
        }

        public final float d() {
            return this.f70161c;
        }

        @qd.l
        public final d e(float f10, float f11) {
            return new d(f10, f11);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Float.compare(this.f70160b, dVar.f70160b) == 0 && Float.compare(this.f70161c, dVar.f70161c) == 0;
        }

        public final float g() {
            return this.f70161c;
        }

        public final float h() {
            return this.f70160b;
        }

        public int hashCode() {
            return Float.hashCode(this.f70161c) + (Float.hashCode(this.f70160b) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Progress(min=");
            sb2.append(this.f70160b);
            sb2.append(", max=");
            return androidx.compose.animation.e.a(sb2, this.f70161c, ')');
        }

        public /* synthetic */ d(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 1.0f : f11);
        }

        public d(float f10, float f11) {
            super(null);
            this.f70160b = f10;
            this.f70161c = f11;
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract float a(@qd.l com.airbnb.lottie.k kVar);

    public abstract float b(@qd.l com.airbnb.lottie.k kVar);

    private h() {
    }
}