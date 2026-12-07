package androidx.paging;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PageEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0004\u0010\u0011\u000f\fB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004JD\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0005*\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJJ\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u0005*\u00020\u00012(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0096@¢\u0006\u0004\b\f\u0010\nJ:\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0096@¢\u0006\u0004\b\u000f\u0010\n\u0082\u0001\u0004\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Landroidx/paging/b2;", "", "T", "<init>", "()V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "", "predicate", "a", "d", "b", "Landroidx/paging/b2$a;", "Landroidx/paging/b2$b;", "Landroidx/paging/b2$c;", "Landroidx/paging/b2$d;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b2<T> {

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J>\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0012R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010\u0012¨\u0006("}, d2 = {"Landroidx/paging/b2$a;", "", "T", "Landroidx/paging/b2;", "Landroidx/paging/r1;", "loadType", "", "minPageOffset", "maxPageOffset", "placeholdersRemaining", "<init>", "(Landroidx/paging/r1;III)V", "", "toString", "()Ljava/lang/String;", "g", "()Landroidx/paging/r1;", "h", "()I", "i", "j", "k", "(Landroidx/paging/r1;III)Landroidx/paging/b2$a;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/paging/r1;", "m", "b", "I", "o", "c", "n", "d", "q", "p", "pageCount", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$Drop\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,297:1\n1#2:298\n*E\n"})
    public static final class a<T> extends b2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final r1 f59636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f59637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59638c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59639d;

        /* JADX INFO: renamed from: androidx.paging.b2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class C0497a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f59640a;

            static {
                int[] iArr = new int[r1.values().length];
                try {
                    iArr[r1.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[r1.PREPEND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f59640a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l r1 loadType, int i10, int i11, int i12) {
            super(null);
            Intrinsics.p(loadType, "loadType");
            this.f59636a = loadType;
            this.f59637b = i10;
            this.f59638c = i11;
            this.f59639d = i12;
            if (loadType == r1.REFRESH) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
            }
            if (p() > 0) {
                if (i12 < 0) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid placeholdersRemaining ", i12).toString());
                }
            } else {
                throw new IllegalArgumentException(("Drop count must be > 0, but was " + p()).toString());
            }
        }

        public static /* synthetic */ a l(a aVar, r1 r1Var, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                r1Var = aVar.f59636a;
            }
            if ((i13 & 2) != 0) {
                i10 = aVar.f59637b;
            }
            if ((i13 & 4) != 0) {
                i11 = aVar.f59638c;
            }
            if ((i13 & 8) != 0) {
                i12 = aVar.f59639d;
            }
            return aVar.k(r1Var, i10, i11, i12);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59636a == aVar.f59636a && this.f59637b == aVar.f59637b && this.f59638c == aVar.f59638c && this.f59639d == aVar.f59639d;
        }

        @qd.l
        public final r1 g() {
            return this.f59636a;
        }

        public final int h() {
            return this.f59637b;
        }

        public int hashCode() {
            return Integer.hashCode(this.f59639d) + androidx.compose.animation.core.r1.a(this.f59638c, androidx.compose.animation.core.r1.a(this.f59637b, this.f59636a.hashCode() * 31, 31), 31);
        }

        public final int i() {
            return this.f59638c;
        }

        public final int j() {
            return this.f59639d;
        }

        @qd.l
        public final a<T> k(@qd.l r1 loadType, int i10, int i11, int i12) {
            Intrinsics.p(loadType, "loadType");
            return new a<>(loadType, i10, i11, i12);
        }

        @qd.l
        public final r1 m() {
            return this.f59636a;
        }

        public final int n() {
            return this.f59638c;
        }

        public final int o() {
            return this.f59637b;
        }

        public final int p() {
            return (this.f59638c - this.f59637b) + 1;
        }

        public final int q() {
            return this.f59639d;
        }

        @qd.l
        public String toString() {
            String str;
            int i10 = C0497a.f59640a[this.f59636a.ordinal()];
            if (i10 == 1) {
                str = "end";
            } else {
                if (i10 != 2) {
                    throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND");
                }
                str = "front";
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("PageEvent.Drop from the ", str, " (\n                    |   minPageOffset: ");
            sbA.append(this.f59637b);
            sbA.append("\n                    |   maxPageOffset: ");
            sbA.append(this.f59638c);
            sbA.append("\n                    |   placeholdersRemaining: ");
            return StringsKt.x(android.support.v4.media.b.a(sbA, this.f59639d, "\n                    |)"), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \b\u0086\b\u0018\u0000 #*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u001fBI\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J@\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\u0011*\u00020\u00012\u001e\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u0012H\u0082\b¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00020\u0000\"\b\b\u0002\u0010\u0011*\u00020\u00012*\u0010\u0013\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00070\u00060\u0012H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0015JD\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u0011*\u00020\u00012\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJJ\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u0011*\u00020\u00012(\u0010\u0013\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u001b0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0096@¢\u0006\u0004\b\u001c\u0010\u001aJ:\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017H\u0096@¢\u0006\u0004\b\u001f\u0010\u001aJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b#\u0010$J\u001c\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u0006HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b,\u0010+J`\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b/\u0010(J\u001a\u00101\u001a\u00020\u001d2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u00103\u001a\u0004\b4\u0010$R#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u00108\u001a\u0004\b9\u0010(R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b;\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010<\u001a\u0004\b=\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b?\u0010+\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006@"}, d2 = {"Landroidx/paging/b2$b;", "", "T", "Landroidx/paging/b2;", "Landroidx/paging/r1;", "loadType", "", "Landroidx/paging/h5;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Landroidx/paging/q1;", "sourceLoadStates", "mediatorLoadStates", "<init>", "(Landroidx/paging/r1;Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;)V", "R", "Lkotlin/Function1;", "transform", "u", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/b2$b;", "v", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "", "predicate", "a", "", "toString", "()Ljava/lang/String;", "g", "()Landroidx/paging/r1;", "h", "()Ljava/util/List;", "i", "()I", "j", "k", "()Landroidx/paging/q1;", "l", "m", "(Landroidx/paging/r1;Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$b;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/paging/r1;", "o", "b", "Ljava/util/List;", "q", "I", "s", "d", "r", "Landroidx/paging/q1;", "t", "f", "p", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$Insert\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,297:1\n128#1,3:298\n131#1,5:305\n123#1,8:310\n131#1,5:326\n123#1,8:331\n131#1,5:346\n123#1,8:351\n131#1,5:366\n1563#2:301\n1634#2,3:302\n1563#2:318\n1634#2,2:319\n1563#2:321\n1634#2,3:322\n1636#2:325\n1563#2:339\n1634#2,2:340\n1878#2,3:342\n1636#2:345\n1563#2:359\n1634#2,2:360\n1878#2,3:362\n1636#2:365\n1803#2,3:371\n27#3,5:374\n*S KotlinDebug\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$Insert\n*L\n123#1:298,3\n123#1:305,5\n137#1:310,8\n137#1:326,5\n148#1:331,8\n148#1:346,5\n166#1:351,8\n166#1:366,5\n123#1:301\n123#1:302,3\n137#1:318\n137#1:319,2\n140#1:321\n140#1:322,3\n137#1:325\n148#1:339\n148#1:340,2\n151#1:342,3\n148#1:345\n166#1:359\n166#1:360,2\n169#1:362,3\n166#1:365\n216#1:371,3\n219#1:374,5\n*E\n"})
    public static final class b<T> extends b2<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        public static final a f59641g = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final r1 f59642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<h5<T>> f59643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f59644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final q1 f59646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private final q1 f59647f;

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00020\u000e\"\b\b\u0002\u0010\u0004*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00060\u00052\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/paging/b2$b$a;", "", "<init>", "()V", "T", "", "Landroidx/paging/h5;", "pages", "", "placeholdersBefore", "placeholdersAfter", "Landroidx/paging/q1;", "sourceLoadStates", "mediatorLoadStates", "Landroidx/paging/b2$b;", "e", "(Ljava/util/List;IILandroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$b;", "c", "(Ljava/util/List;ILandroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$b;", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public static /* synthetic */ b b(a aVar, List list, int i10, q1 q1Var, q1 q1Var2, int i11, Object obj) {
                if ((i11 & 8) != 0) {
                    q1Var2 = null;
                }
                return aVar.a(list, i10, q1Var, q1Var2);
            }

            public static /* synthetic */ b d(a aVar, List list, int i10, q1 q1Var, q1 q1Var2, int i11, Object obj) {
                if ((i11 & 8) != 0) {
                    q1Var2 = null;
                }
                return aVar.c(list, i10, q1Var, q1Var2);
            }

            public static /* synthetic */ b f(a aVar, List list, int i10, int i11, q1 q1Var, q1 q1Var2, int i12, Object obj) {
                if ((i12 & 16) != 0) {
                    q1Var2 = null;
                }
                return aVar.e(list, i10, i11, q1Var, q1Var2);
            }

            @qd.l
            public final <T> b<T> a(@qd.l List<h5<T>> pages, int i10, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var) {
                Intrinsics.p(pages, "pages");
                Intrinsics.p(sourceLoadStates, "sourceLoadStates");
                return new b<>(r1.APPEND, pages, -1, i10, sourceLoadStates, q1Var, null);
            }

            @qd.l
            public final <T> b<T> c(@qd.l List<h5<T>> pages, int i10, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var) {
                Intrinsics.p(pages, "pages");
                Intrinsics.p(sourceLoadStates, "sourceLoadStates");
                return new b<>(r1.PREPEND, pages, i10, -1, sourceLoadStates, q1Var, null);
            }

            @qd.l
            public final <T> b<T> e(@qd.l List<h5<T>> pages, int i10, int i11, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var) {
                Intrinsics.p(pages, "pages");
                Intrinsics.p(sourceLoadStates, "sourceLoadStates");
                return new b<>(r1.REFRESH, pages, i10, i11, sourceLoadStates, q1Var, null);
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {org.objectweb.asm.w.f117661e3}, m = "filter", n = {"predicate", "this_$iv$iv", "destination$iv$iv$iv", "it", "data", "originalIndices", "t", "index$iv", "index"}, s = {"L$0", "L$1", "L$3", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1"}, v = 1)
        static final class C0498b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59648a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59649b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59650c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59651d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f59652e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f59653f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f59654g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f59655h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f59656i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f59657j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f59658k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f59659l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f59660m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f59661n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ b<T> f59662o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f59663p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0498b(b<T> bVar, Continuation<? super C0498b> continuation) {
                super(continuation);
                this.f59662o = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59661n = obj;
                this.f59663p |= Integer.MIN_VALUE;
                return this.f59662o.a(null, this);
            }
        }

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {152}, m = "flatMap", n = {"transform", "this_$iv$iv", "destination$iv$iv$iv", "it", "data", "originalIndices", "index$iv", "index"}, s = {"L$0", "L$1", "L$3", "L$5", "L$6", "L$7", "I$0", "I$1"}, v = 1)
        static final class c<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59664a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59665b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59666c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59667d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f59668e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f59669f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f59670g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f59671h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f59672i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f59673j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f59674k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            int f59675l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f59676m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f59677n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ b<T> f59678o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            int f59679p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(b<T> bVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f59678o = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59677n = obj;
                this.f59679p |= Integer.MIN_VALUE;
                return this.f59678o.c(null, this);
            }
        }

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$Insert", f = "PageEvent.kt", i = {0, 0, 0, 0, 0}, l = {140}, m = "map", n = {"transform", "this_$iv$iv", "destination$iv$iv$iv", "it", "destination$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$5", "L$7"}, v = 1)
        static final class d<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59681b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59682c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59683d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f59684e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f59685f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            Object f59686g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            Object f59687h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            Object f59688i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f59689j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f59690k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f59691l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ b<T> f59692m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f59693n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(b<T> bVar, Continuation<? super d> continuation) {
                super(continuation);
                this.f59692m = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59691l = obj;
                this.f59693n |= Integer.MIN_VALUE;
                return this.f59692m.e(null, this);
            }
        }

        public /* synthetic */ b(r1 r1Var, List list, int i10, int i11, q1 q1Var, q1 q1Var2, DefaultConstructorMarker defaultConstructorMarker) {
            this(r1Var, list, i10, i11, q1Var, q1Var2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ b n(b bVar, r1 r1Var, List list, int i10, int i11, q1 q1Var, q1 q1Var2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                r1Var = bVar.f59642a;
            }
            if ((i12 & 2) != 0) {
                list = bVar.f59643b;
            }
            if ((i12 & 4) != 0) {
                i10 = bVar.f59644c;
            }
            if ((i12 & 8) != 0) {
                i11 = bVar.f59645d;
            }
            if ((i12 & 16) != 0) {
                q1Var = bVar.f59646e;
            }
            if ((i12 & 32) != 0) {
                q1Var2 = bVar.f59647f;
            }
            q1 q1Var3 = q1Var;
            q1 q1Var4 = q1Var2;
            return bVar.m(r1Var, list, i10, i11, q1Var3, q1Var4);
        }

        private final <R> b<R> u(Function1<? super h5<T>, h5<R>> function1) {
            r1 r1Var = this.f59642a;
            List<h5<T>> list = this.f59643b;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(function1.invoke(it.next()));
            }
            return new b<>(r1Var, arrayList, this.f59644c, this.f59645d, this.f59646e, this.f59647f);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x012b  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0140  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0095 -> B:18:0x00b6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00e8 -> B:26:0x00f8). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(@qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super b2<T>> continuation) {
            C0498b c0498b;
            Iterator<T> it;
            b<T> bVar;
            Collection collection;
            r1 r1Var;
            Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function22;
            if (continuation instanceof C0498b) {
                c0498b = (C0498b) continuation;
                int i10 = c0498b.f59663p;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0498b.f59663p = i10 - Integer.MIN_VALUE;
                } else {
                    c0498b = new C0498b(this, continuation);
                }
            }
            Object obj = c0498b.f59661n;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0498b.f59663p;
            if (i11 == 0) {
                ResultKt.n(obj);
                r1 r1Var2 = this.f59642a;
                List<h5<T>> list = this.f59643b;
                ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
                it = list.iterator();
                bVar = this;
                collection = arrayList;
                r1Var = r1Var2;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iIntValue = c0498b.f59660m;
                int i12 = c0498b.f59659l;
                Collection collection2 = (Collection) c0498b.f59658k;
                Object obj2 = c0498b.f59657j;
                Iterator<T> it2 = (Iterator) c0498b.f59656i;
                List list2 = (List) c0498b.f59655h;
                List list3 = (List) c0498b.f59654g;
                h5 h5Var = (h5) c0498b.f59653f;
                Iterator<T> it3 = (Iterator) c0498b.f59652e;
                Collection collection3 = (Collection) c0498b.f59651d;
                r1 r1Var3 = (r1) c0498b.f59650c;
                b<T> bVar2 = (b) c0498b.f59649b;
                Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function23 = (Function2) c0498b.f59648a;
                ResultKt.n(obj);
                b<T> bVar3 = bVar2;
                r1Var = r1Var3;
                int i13 = i12;
                collection = collection3;
                h5 h5Var2 = h5Var;
                List list4 = list3;
                List list5 = list2;
                Iterator<T> it4 = it2;
                Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function24 = function23;
                Object obj3 = obj;
                if (((Boolean) obj3).booleanValue()) {
                    list4.add(obj2);
                    List<Integer> listH = h5Var2.h();
                    if (listH != null) {
                        iIntValue = listH.get(iIntValue).intValue();
                    }
                    list5.add(new Integer(iIntValue));
                }
                function22 = function24;
                b<T> bVar4 = bVar3;
                Iterator<T> it5 = it4;
                List arrayList2 = list5;
                List list6 = list4;
                it = it3;
                h5 h5Var3 = h5Var2;
                int i14 = i13;
                if (it5.hasNext()) {
                    Object next = it5.next();
                    i13 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt.b0();
                        throw null;
                    }
                    c0498b.f59648a = function22;
                    c0498b.f59649b = bVar4;
                    c0498b.f59650c = r1Var;
                    c0498b.f59651d = collection;
                    c0498b.f59652e = it;
                    c0498b.f59653f = h5Var3;
                    c0498b.f59654g = list6;
                    c0498b.f59655h = arrayList2;
                    c0498b.f59656i = it5;
                    c0498b.f59657j = next;
                    c0498b.f59658k = collection2;
                    c0498b.f59659l = i13;
                    c0498b.f59660m = i14;
                    c0498b.f59663p = 1;
                    Object objInvoke = function22.invoke(next, c0498b);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function25 = function22;
                    obj3 = objInvoke;
                    function24 = function25;
                    h5 h5Var4 = h5Var3;
                    it3 = it;
                    iIntValue = i14;
                    list4 = list6;
                    list5 = arrayList2;
                    it4 = it5;
                    bVar3 = bVar4;
                    obj2 = next;
                    h5Var2 = h5Var4;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                    function22 = function24;
                    b<T> bVar42 = bVar3;
                    Iterator<T> it52 = it4;
                    List arrayList22 = list5;
                    List list62 = list4;
                    it = it3;
                    h5 h5Var32 = h5Var2;
                    int i142 = i13;
                    if (it52.hasNext()) {
                        collection2.add(new h5(h5Var32.j(), list62, h5Var32.i(), arrayList22));
                        bVar = bVar42;
                        if (it.hasNext()) {
                            return new b(r1Var, (List) collection, bVar.f59644c, bVar.f59645d, bVar.f59646e, bVar.f59647f);
                        }
                        h5 h5Var5 = (h5) it.next();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList22 = new ArrayList();
                        i142 = 0;
                        list62 = arrayList3;
                        it52 = h5Var5.g().iterator();
                        h5Var32 = h5Var5;
                        bVar42 = bVar;
                        collection2 = collection;
                        if (it52.hasNext()) {
                        }
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x011f A[LOOP:0: B:29:0x0115->B:31:0x011f, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:35:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0150  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009c -> B:18:0x00bd). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00f4 -> B:26:0x0100). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object c(@qd.l Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
            c cVar;
            Iterator<T> it;
            b<T> bVar;
            Collection collection;
            r1 r1Var;
            Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function22;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i10 = cVar.f59679p;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar.f59679p = i10 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(this, continuation);
                }
            }
            Object obj = cVar.f59677n;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = cVar.f59679p;
            if (i11 == 0) {
                ResultKt.n(obj);
                r1 r1Var2 = this.f59642a;
                List<h5<T>> list = this.f59643b;
                ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
                it = list.iterator();
                bVar = this;
                collection = arrayList;
                r1Var = r1Var2;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = cVar.f59676m;
                int i13 = cVar.f59675l;
                Collection collection2 = (Collection) cVar.f59674k;
                Collection collection3 = (Collection) cVar.f59673j;
                Iterator<T> it2 = (Iterator) cVar.f59672i;
                List list2 = (List) cVar.f59671h;
                List list3 = (List) cVar.f59670g;
                h5 h5Var = (h5) cVar.f59669f;
                Iterator<T> it3 = (Iterator) cVar.f59668e;
                Collection collection4 = (Collection) cVar.f59667d;
                r1 r1Var3 = (r1) cVar.f59666c;
                b<T> bVar2 = (b) cVar.f59665b;
                Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function23 = (Function2) cVar.f59664a;
                ResultKt.n(obj);
                c cVar2 = cVar;
                Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function24 = function23;
                Object obj2 = obj;
                h5 h5Var2 = h5Var;
                int iIntValue = i12;
                c cVar3 = cVar2;
                b<T> bVar3 = bVar2;
                r1Var = r1Var3;
                int i14 = i13;
                collection = collection4;
                List list4 = list3;
                List list5 = list2;
                Iterator<T> it4 = it2;
                CollectionsKt.s0(collection3, (Iterable) obj2);
                List<Integer> listH = h5Var2.h();
                if (listH != null) {
                    iIntValue = listH.get(iIntValue).intValue();
                }
                while (list5.size() < list4.size()) {
                    list5.add(new Integer(iIntValue));
                }
                function22 = function24;
                cVar = cVar3;
                b<T> bVar4 = bVar3;
                Iterator<T> it5 = it4;
                List arrayList2 = list5;
                it = it3;
                List list6 = list4;
                iIntValue = i14;
                h5 h5Var3 = h5Var2;
                if (it5.hasNext()) {
                    T next = it5.next();
                    i14 = iIntValue + 1;
                    if (iIntValue < 0) {
                        CollectionsKt.b0();
                        throw null;
                    }
                    List list7 = list6;
                    cVar.f59664a = function22;
                    cVar.f59665b = bVar4;
                    cVar.f59666c = r1Var;
                    cVar.f59667d = collection;
                    cVar.f59668e = it;
                    cVar.f59669f = h5Var3;
                    cVar.f59670g = list6;
                    cVar.f59671h = arrayList2;
                    cVar.f59672i = it5;
                    cVar.f59673j = list7;
                    cVar.f59674k = collection2;
                    cVar.f59675l = i14;
                    cVar.f59676m = iIntValue;
                    cVar.f59679p = 1;
                    Object objInvoke = function22.invoke(next, cVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    h5Var2 = h5Var3;
                    it3 = it;
                    cVar3 = cVar;
                    function24 = function22;
                    obj2 = objInvoke;
                    list4 = list6;
                    list5 = arrayList2;
                    it4 = it5;
                    bVar3 = bVar4;
                    collection3 = list7;
                    CollectionsKt.s0(collection3, (Iterable) obj2);
                    List<Integer> listH2 = h5Var2.h();
                    if (listH2 != null) {
                    }
                    while (list5.size() < list4.size()) {
                    }
                    function22 = function24;
                    cVar = cVar3;
                    b<T> bVar42 = bVar3;
                    Iterator<T> it52 = it4;
                    List arrayList22 = list5;
                    it = it3;
                    List list62 = list4;
                    iIntValue = i14;
                    h5 h5Var32 = h5Var2;
                    if (it52.hasNext()) {
                        collection2.add(new h5(h5Var32.j(), list62, h5Var32.i(), arrayList22));
                        bVar = bVar42;
                        if (it.hasNext()) {
                            return new b(r1Var, (List) collection, bVar.f59644c, bVar.f59645d, bVar.f59646e, bVar.f59647f);
                        }
                        h5 h5Var4 = (h5) it.next();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList22 = new ArrayList();
                        iIntValue = 0;
                        list62 = arrayList3;
                        it52 = h5Var4.g().iterator();
                        h5Var32 = h5Var4;
                        bVar42 = bVar;
                        collection2 = collection;
                        if (it52.hasNext()) {
                        }
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b2  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00e8  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0089 -> B:18:0x00ac). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00d6 -> B:24:0x00de). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object e(@qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
            d dVar;
            Collection arrayList;
            Iterator<T> it;
            b<T> bVar;
            r1 r1Var;
            Function2<? super T, ? super Continuation<? super R>, ? extends Object> function22;
            if (continuation instanceof d) {
                dVar = (d) continuation;
                int i10 = dVar.f59693n;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    dVar.f59693n = i10 - Integer.MIN_VALUE;
                } else {
                    dVar = new d(this, continuation);
                }
            }
            Object obj = dVar.f59691l;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = dVar.f59693n;
            if (i11 == 0) {
                ResultKt.n(obj);
                r1 r1Var2 = this.f59642a;
                List<h5<T>> list = this.f59643b;
                arrayList = new ArrayList(CollectionsKt.d0(list, 10));
                it = list.iterator();
                bVar = this;
                r1Var = r1Var2;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Collection collection = (Collection) dVar.f59690k;
                Collection collection2 = (Collection) dVar.f59689j;
                Iterator<T> it2 = (Iterator) dVar.f59688i;
                Collection collection3 = (Collection) dVar.f59687h;
                int[] iArrJ = (int[]) dVar.f59686g;
                h5 h5Var = (h5) dVar.f59685f;
                Iterator<T> it3 = (Iterator) dVar.f59684e;
                Collection collection4 = (Collection) dVar.f59683d;
                r1 r1Var3 = (r1) dVar.f59682c;
                b<T> bVar2 = (b) dVar.f59681b;
                Function2<? super T, ? super Continuation<? super R>, ? extends Object> function23 = (Function2) dVar.f59680a;
                ResultKt.n(obj);
                h5 h5Var2 = h5Var;
                Iterator<T> it4 = it2;
                r1 r1Var4 = r1Var3;
                Collection collection5 = collection3;
                b<T> bVar3 = bVar2;
                collection2.add(obj);
                function22 = function23;
                Iterator<T> it5 = it3;
                Collection collection6 = collection4;
                Collection arrayList2 = collection5;
                h5 h5Var3 = h5Var2;
                if (it4.hasNext()) {
                    T next = it4.next();
                    dVar.f59680a = function22;
                    dVar.f59681b = bVar3;
                    dVar.f59682c = r1Var4;
                    dVar.f59683d = collection6;
                    dVar.f59684e = it5;
                    dVar.f59685f = h5Var3;
                    dVar.f59686g = iArrJ;
                    dVar.f59687h = arrayList2;
                    dVar.f59688i = it4;
                    dVar.f59689j = arrayList2;
                    dVar.f59690k = collection;
                    dVar.f59693n = 1;
                    Object objInvoke = function22.invoke(next, dVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    h5Var2 = h5Var3;
                    collection4 = collection6;
                    collection2 = arrayList2;
                    it3 = it5;
                    function23 = function22;
                    obj = objInvoke;
                    collection5 = collection2;
                    collection2.add(obj);
                    function22 = function23;
                    Iterator<T> it52 = it3;
                    Collection collection62 = collection4;
                    Collection arrayList22 = collection5;
                    h5 h5Var32 = h5Var2;
                    if (it4.hasNext()) {
                        collection.add(new h5(iArrJ, (List) arrayList22, h5Var32.i(), h5Var32.h()));
                        it = it52;
                        arrayList = collection62;
                        r1Var = r1Var4;
                        bVar = bVar3;
                        if (it.hasNext()) {
                            return new b(r1Var, (List) arrayList, bVar.f59644c, bVar.f59645d, bVar.f59646e, bVar.f59647f);
                        }
                        h5 h5Var4 = (h5) it.next();
                        iArrJ = h5Var4.j();
                        List<T> listG = h5Var4.g();
                        arrayList22 = new ArrayList(CollectionsKt.d0(listG, 10));
                        it4 = listG.iterator();
                        h5Var32 = h5Var4;
                        bVar3 = bVar;
                        r1Var4 = r1Var;
                        collection62 = arrayList;
                        it52 = it;
                        collection = collection62;
                        if (it4.hasNext()) {
                        }
                    }
                }
            }
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f59642a == bVar.f59642a && Intrinsics.g(this.f59643b, bVar.f59643b) && this.f59644c == bVar.f59644c && this.f59645d == bVar.f59645d && Intrinsics.g(this.f59646e, bVar.f59646e) && Intrinsics.g(this.f59647f, bVar.f59647f);
        }

        @qd.l
        public final r1 g() {
            return this.f59642a;
        }

        @qd.l
        public final List<h5<T>> h() {
            return this.f59643b;
        }

        public int hashCode() {
            int iHashCode = (this.f59646e.hashCode() + androidx.compose.animation.core.r1.a(this.f59645d, androidx.compose.animation.core.r1.a(this.f59644c, androidx.compose.foundation.layout.c5.a(this.f59643b, this.f59642a.hashCode() * 31, 31), 31), 31)) * 31;
            q1 q1Var = this.f59647f;
            return iHashCode + (q1Var == null ? 0 : q1Var.hashCode());
        }

        public final int i() {
            return this.f59644c;
        }

        public final int j() {
            return this.f59645d;
        }

        @qd.l
        public final q1 k() {
            return this.f59646e;
        }

        @qd.m
        public final q1 l() {
            return this.f59647f;
        }

        @qd.l
        public final b<T> m(@qd.l r1 loadType, @qd.l List<h5<T>> pages, int i10, int i11, @qd.l q1 sourceLoadStates, @qd.m q1 q1Var) {
            Intrinsics.p(loadType, "loadType");
            Intrinsics.p(pages, "pages");
            Intrinsics.p(sourceLoadStates, "sourceLoadStates");
            return new b<>(loadType, pages, i10, i11, sourceLoadStates, q1Var);
        }

        @qd.l
        public final r1 o() {
            return this.f59642a;
        }

        @qd.m
        public final q1 p() {
            return this.f59647f;
        }

        @qd.l
        public final List<h5<T>> q() {
            return this.f59643b;
        }

        public final int r() {
            return this.f59645d;
        }

        public final int s() {
            return this.f59644c;
        }

        @qd.l
        public final q1 t() {
            return this.f59646e;
        }

        @qd.l
        public String toString() {
            List<T> listG;
            List<T> listG2;
            Iterator<T> it = this.f59643b.iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((h5) it.next()).g().size();
            }
            int i10 = this.f59644c;
            String strValueOf = i10 != -1 ? String.valueOf(i10) : "none";
            int i11 = this.f59645d;
            String strValueOf2 = i11 != -1 ? String.valueOf(i11) : "none";
            q1 q1Var = this.f59647f;
            StringBuilder sb2 = new StringBuilder("PageEvent.Insert for ");
            sb2.append(this.f59642a);
            sb2.append(", with ");
            sb2.append(size);
            sb2.append(" items (\n                    |   first item: ");
            h5 h5Var = (h5) CollectionsKt.L2(this.f59643b);
            sb2.append((h5Var == null || (listG2 = h5Var.g()) == null) ? null : CollectionsKt.L2(listG2));
            sb2.append("\n                    |   last item: ");
            h5 h5Var2 = (h5) CollectionsKt.A3(this.f59643b);
            sb2.append((h5Var2 == null || (listG = h5Var2.g()) == null) ? null : CollectionsKt.A3(listG));
            sb2.append("\n                    |   placeholdersBefore: ");
            sb2.append(strValueOf);
            sb2.append("\n                    |   placeholdersAfter: ");
            sb2.append(strValueOf2);
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.f59646e);
            sb2.append("\n                    ");
            String string = sb2.toString();
            if (q1Var != null) {
                string = string + "|   mediatorLoadStates: " + q1Var + '\n';
            }
            return StringsKt.x(string + "|)", null, 1, null);
        }

        @qd.l
        public final <R> b<R> v(@qd.l Function1<? super List<h5<T>>, ? extends List<h5<R>>> transform) {
            Intrinsics.p(transform, "transform");
            return new b<>(this.f59642a, transform.invoke(this.f59643b), this.f59644c, this.f59645d, this.f59646e, this.f59647f);
        }

        private b(r1 r1Var, List<h5<T>> list, int i10, int i11, q1 q1Var, q1 q1Var2) {
            super(null);
            this.f59642a = r1Var;
            this.f59643b = list;
            this.f59644c = i10;
            this.f59645d = i11;
            this.f59646e = q1Var;
            this.f59647f = q1Var2;
            if (r1Var != r1.APPEND && i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Prepend insert defining placeholdersBefore must be > 0, but was ", i10).toString());
            }
            if (r1Var != r1.PREPEND && i11 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Append insert defining placeholdersAfter must be > 0, but was ", i11).toString());
            }
            if (r1Var == r1.REFRESH && list.isEmpty()) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
            }
        }

        /* synthetic */ b(r1 r1Var, List list, int i10, int i11, q1 q1Var, q1 q1Var2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(r1Var, list, i10, i11, q1Var, (i12 & 32) != 0 ? null : q1Var2);
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Landroidx/paging/b2$c;", "", "T", "Landroidx/paging/b2;", "Landroidx/paging/q1;", "source", "mediator", "<init>", "(Landroidx/paging/q1;Landroidx/paging/q1;)V", "", "toString", "()Ljava/lang/String;", "g", "()Landroidx/paging/q1;", "h", "i", "(Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/b2$c;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/paging/q1;", "l", "b", "k", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$LoadStateUpdate\n+ 2 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,297:1\n27#2,5:298\n*S KotlinDebug\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$LoadStateUpdate\n*L\n279#1:298,5\n*E\n"})
    public static final class c<T> extends b2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final q1 f59694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final q1 f59695b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@qd.l q1 source, @qd.m q1 q1Var) {
            super(null);
            Intrinsics.p(source, "source");
            this.f59694a = source;
            this.f59695b = q1Var;
        }

        public static /* synthetic */ c j(c cVar, q1 q1Var, q1 q1Var2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                q1Var = cVar.f59694a;
            }
            if ((i10 & 2) != 0) {
                q1Var2 = cVar.f59695b;
            }
            return cVar.i(q1Var, q1Var2);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f59694a, cVar.f59694a) && Intrinsics.g(this.f59695b, cVar.f59695b);
        }

        @qd.l
        public final q1 g() {
            return this.f59694a;
        }

        @qd.m
        public final q1 h() {
            return this.f59695b;
        }

        public int hashCode() {
            int iHashCode = this.f59694a.hashCode() * 31;
            q1 q1Var = this.f59695b;
            return iHashCode + (q1Var == null ? 0 : q1Var.hashCode());
        }

        @qd.l
        public final c<T> i(@qd.l q1 source, @qd.m q1 q1Var) {
            Intrinsics.p(source, "source");
            return new c<>(source, q1Var);
        }

        @qd.m
        public final q1 k() {
            return this.f59695b;
        }

        @qd.l
        public final q1 l() {
            return this.f59694a;
        }

        @qd.l
        public String toString() {
            q1 q1Var = this.f59695b;
            String str = "PageEvent.LoadStateUpdate (\n                    |   sourceLoadStates: " + this.f59694a + "\n                    ";
            if (q1Var != null) {
                str = str + "|   mediatorLoadStates: " + q1Var + '\n';
            }
            return StringsKt.x(str + "|)", null, 1, null);
        }

        public /* synthetic */ c(q1 q1Var, q1 q1Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(q1Var, (i10 & 2) != 0 ? null : q1Var2);
        }
    }

    public /* synthetic */ b2(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    static /* synthetic */ <T> Object b(b2<T> b2Var, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super b2<T>> continuation) {
        return b2Var;
    }

    static /* synthetic */ <T, R> Object d(b2<T> b2Var, Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, Continuation<? super b2<R>> continuation) {
        Intrinsics.n(b2Var, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.flatMap>");
        return b2Var;
    }

    static /* synthetic */ <T, R> Object f(b2<T> b2Var, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super b2<R>> continuation) {
        Intrinsics.n(b2Var, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.PageEvent.map>");
        return b2Var;
    }

    @qd.m
    public Object a(@qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super b2<T>> continuation) {
        return this;
    }

    @qd.m
    public <R> Object c(@qd.l Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
        return this;
    }

    @qd.m
    public <R> Object e(@qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
        return this;
    }

    private b2() {
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003BA\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJD\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u000e*\u00020\u00012\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\b\b\u0002\u0010\u000e*\u00020\u00012(\u0010\u0011\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00140\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@¢\u0006\u0004\b\u0015\u0010\u0013J:\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0096@¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b#\u0010\"JR\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b&\u0010\"J\u001a\u0010(\u001a\u00020\u00162\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b+\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b/\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\"R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u00101\u001a\u0004\b3\u0010\"¨\u00064"}, d2 = {"Landroidx/paging/b2$d;", "", "T", "Landroidx/paging/b2;", "", "data", "Landroidx/paging/q1;", "sourceLoadStates", "mediatorLoadStates", "", "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)V", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "", "predicate", "a", "", "toString", "()Ljava/lang/String;", "g", "()Ljava/util/List;", "h", "()Landroidx/paging/q1;", "i", "j", "()I", "k", "l", "(Ljava/util/List;Landroidx/paging/q1;Landroidx/paging/q1;II)Landroidx/paging/b2$d;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "n", "b", "Landroidx/paging/q1;", "r", "o", "d", "I", "q", "p", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,297:1\n1563#2:298\n1634#2,3:299\n1374#2:302\n1460#2,5:303\n774#2:308\n865#2,2:309\n27#3,5:311\n*S KotlinDebug\n*F\n+ 1 PageEvent.kt\nandroidx/paging/PageEvent$StaticList\n*L\n50#1:298\n50#1:299,3\n62#1:302\n62#1:303,5\n72#1:308\n72#1:309,2\n81#1:311,5\n*E\n"})
    public static final class d<T> extends b2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<T> f59696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final q1 f59697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final q1 f59698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f59699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f59700e;

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", i = {0, 0, 0}, l = {72}, m = "filter", n = {"predicate", "destination$iv$iv", "element$iv$iv"}, s = {"L$0", "L$1", "L$3"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59701a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59702b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59703c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59704d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f59705e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d<T> f59706f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f59707g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d<T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.f59706f = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59705e = obj;
                this.f59707g |= Integer.MIN_VALUE;
                return this.f59706f.a(null, this);
            }
        }

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", i = {0, 0}, l = {62}, m = "flatMap", n = {"transform", "destination$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
        static final class b<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59708a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59709b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59710c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f59711d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d<T> f59712e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f59713f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d<T> dVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f59712e = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59711d = obj;
                this.f59713f |= Integer.MIN_VALUE;
                return this.f59712e.c(null, this);
            }
        }

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.PageEvent$StaticList", f = "PageEvent.kt", i = {0, 0}, l = {50}, m = "map", n = {"transform", "destination$iv$iv"}, s = {"L$0", "L$1"}, v = 1)
        static final class c<R> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59714a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59715b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59716c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f59717d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f59718e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ d<T> f59719f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f59720g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d<T> dVar, Continuation<? super c> continuation) {
                super(continuation);
                this.f59719f = dVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f59718e = obj;
                this.f59720g |= Integer.MIN_VALUE;
                return this.f59719f.e(null, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(@qd.l List<? extends T> data, @qd.m q1 q1Var, @qd.m q1 q1Var2, int i10, int i11) {
            super(null);
            Intrinsics.p(data, "data");
            this.f59696a = data;
            this.f59697b = q1Var;
            this.f59698c = q1Var2;
            this.f59699d = i10;
            this.f59700e = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ d m(d dVar, List list, q1 q1Var, q1 q1Var2, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                list = dVar.f59696a;
            }
            if ((i12 & 2) != 0) {
                q1Var = dVar.f59697b;
            }
            if ((i12 & 4) != 0) {
                q1Var2 = dVar.f59698c;
            }
            if ((i12 & 8) != 0) {
                i10 = dVar.f59699d;
            }
            if ((i12 & 16) != 0) {
                i11 = dVar.f59700e;
            }
            int i13 = i11;
            q1 q1Var3 = q1Var2;
            return dVar.l(list, q1Var, q1Var3, i10, i13);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006a -> B:21:0x006e). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(@qd.l Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @qd.l Continuation<? super b2<T>> continuation) {
            a aVar;
            Collection arrayList;
            Iterator<T> it;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f59707g;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f59707g = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            }
            Object obj = aVar.f59705e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f59707g;
            if (i11 == 0) {
                ResultKt.n(obj);
                List<T> list = this.f59696a;
                arrayList = new ArrayList();
                it = list.iterator();
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = aVar.f59704d;
                it = (Iterator) aVar.f59703c;
                arrayList = (Collection) aVar.f59702b;
                Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function22 = (Function2) aVar.f59701a;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                    arrayList.add(obj2);
                }
                function2 = function22;
                if (it.hasNext()) {
                    Object next = it.next();
                    aVar.f59701a = function2;
                    aVar.f59702b = arrayList;
                    aVar.f59703c = it;
                    aVar.f59704d = next;
                    aVar.f59707g = 1;
                    Object objInvoke = function2.invoke(next, aVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    function22 = function2;
                    obj2 = next;
                    obj = objInvoke;
                    if (((Boolean) obj).booleanValue()) {
                    }
                    function2 = function22;
                    if (it.hasNext()) {
                        return new d((List) arrayList, this.f59697b, this.f59698c, this.f59699d, this.f59700e);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0067 -> B:21:0x006a). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object c(@qd.l Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
            b bVar;
            Collection arrayList;
            Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function22;
            Iterator<T> it;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f59713f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f59713f = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            }
            Object obj = bVar.f59711d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f59713f;
            if (i11 == 0) {
                ResultKt.n(obj);
                List<T> list = this.f59696a;
                arrayList = new ArrayList();
                Iterator<T> it2 = list.iterator();
                function22 = function2;
                it = it2;
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f59710c;
                arrayList = (Collection) bVar.f59709b;
                Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function23 = (Function2) bVar.f59708a;
                ResultKt.n(obj);
                CollectionsKt.s0(arrayList, (Iterable) obj);
                function22 = function23;
                if (it.hasNext()) {
                    T next = it.next();
                    bVar.f59708a = function22;
                    bVar.f59709b = arrayList;
                    bVar.f59710c = it;
                    bVar.f59713f = 1;
                    Object objInvoke = function22.invoke(next, bVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    function23 = function22;
                    obj = objInvoke;
                    CollectionsKt.s0(arrayList, (Iterable) obj);
                    function22 = function23;
                    if (it.hasNext()) {
                        return new d((List) arrayList, this.f59697b, this.f59698c, this.f59699d, this.f59700e);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0074 -> B:21:0x0077). Please report as a decompilation issue!!! */
        @Override // androidx.paging.b2
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object e(@qd.l Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super b2<R>> continuation) {
            c cVar;
            Function2<? super T, ? super Continuation<? super R>, ? extends Object> function22;
            Collection collection;
            Iterator<T> it;
            if (continuation instanceof c) {
                cVar = (c) continuation;
                int i10 = cVar.f59720g;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar.f59720g = i10 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(this, continuation);
                }
            }
            Object obj = cVar.f59718e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = cVar.f59720g;
            if (i11 == 0) {
                ResultKt.n(obj);
                List<T> list = this.f59696a;
                ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
                Iterator<T> it2 = list.iterator();
                function22 = function2;
                collection = arrayList;
                it = it2;
                if (it.hasNext()) {
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (Collection) cVar.f59717d;
                it = (Iterator) cVar.f59716c;
                Collection collection2 = (Collection) cVar.f59715b;
                Function2<? super T, ? super Continuation<? super R>, ? extends Object> function23 = (Function2) cVar.f59714a;
                ResultKt.n(obj);
                collection.add(obj);
                collection = collection2;
                function22 = function23;
                if (it.hasNext()) {
                    T next = it.next();
                    cVar.f59714a = function22;
                    cVar.f59715b = collection;
                    cVar.f59716c = it;
                    cVar.f59717d = collection;
                    cVar.f59720g = 1;
                    Object objInvoke = function22.invoke(next, cVar);
                    if (objInvoke == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    function23 = function22;
                    obj = objInvoke;
                    collection2 = collection;
                    collection.add(obj);
                    collection = collection2;
                    function22 = function23;
                    if (it.hasNext()) {
                        return new d((List) collection, this.f59697b, this.f59698c, this.f59699d, this.f59700e);
                    }
                }
            }
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.g(this.f59696a, dVar.f59696a) && Intrinsics.g(this.f59697b, dVar.f59697b) && Intrinsics.g(this.f59698c, dVar.f59698c) && this.f59699d == dVar.f59699d && this.f59700e == dVar.f59700e;
        }

        @qd.l
        public final List<T> g() {
            return this.f59696a;
        }

        @qd.m
        public final q1 h() {
            return this.f59697b;
        }

        public int hashCode() {
            int iHashCode = this.f59696a.hashCode() * 31;
            q1 q1Var = this.f59697b;
            int iHashCode2 = (iHashCode + (q1Var == null ? 0 : q1Var.hashCode())) * 31;
            q1 q1Var2 = this.f59698c;
            return Integer.hashCode(this.f59700e) + androidx.compose.animation.core.r1.a(this.f59699d, (iHashCode2 + (q1Var2 != null ? q1Var2.hashCode() : 0)) * 31, 31);
        }

        @qd.m
        public final q1 i() {
            return this.f59698c;
        }

        public final int j() {
            return this.f59699d;
        }

        public final int k() {
            return this.f59700e;
        }

        @qd.l
        public final d<T> l(@qd.l List<? extends T> data, @qd.m q1 q1Var, @qd.m q1 q1Var2, int i10, int i11) {
            Intrinsics.p(data, "data");
            return new d<>(data, q1Var, q1Var2, i10, i11);
        }

        @qd.l
        public final List<T> n() {
            return this.f59696a;
        }

        @qd.m
        public final q1 o() {
            return this.f59698c;
        }

        public final int p() {
            return this.f59700e;
        }

        public final int q() {
            return this.f59699d;
        }

        @qd.m
        public final q1 r() {
            return this.f59697b;
        }

        @qd.l
        public String toString() {
            q1 q1Var = this.f59698c;
            StringBuilder sb2 = new StringBuilder("PageEvent.StaticList with ");
            sb2.append(this.f59696a.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(CollectionsKt.L2(this.f59696a));
            sb2.append("\n                    |   last item: ");
            sb2.append(CollectionsKt.A3(this.f59696a));
            sb2.append("\n                    |   sourceLoadStates: ");
            sb2.append(this.f59697b);
            sb2.append(",\n                    |   placeholdersBefore: ");
            sb2.append(this.f59699d);
            sb2.append(",\n                    |   placeholdersAfter: ");
            String strA = android.support.v4.media.b.a(sb2, this.f59700e, ",\n                    ");
            if (q1Var != null) {
                strA = strA + "|   mediatorLoadStates: " + q1Var + '\n';
            }
            return StringsKt.x(strA + "|)", null, 1, null);
        }

        public /* synthetic */ d(List list, q1 q1Var, q1 q1Var2, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i12 & 2) != 0 ? null : q1Var, (i12 & 4) != 0 ? null : q1Var2, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0 : i11);
        }
    }
}