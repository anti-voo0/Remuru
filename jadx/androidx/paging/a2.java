package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/a2;", "", "<init>", "()V", "T", "Landroidx/paging/a4;", "oldList", "newList", "Landroidx/recyclerview/widget/v;", "callback", "Landroidx/paging/z3;", "diffResult", "", "a", "(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/v;Landroidx/paging/z3;)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a2 f59583a = new a2();

    /* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\f\b\u0002\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001!B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\n\u001a\u00020\t*\u00020\tH\u0082\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u000eJ\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ)\u0010!\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0016\u0010)\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010*\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010%¨\u0006+"}, d2 = {"Landroidx/paging/a2$a;", "T", "Landroidx/recyclerview/widget/v;", "Landroidx/paging/a4;", "oldList", "newList", "callback", "<init>", "(Landroidx/paging/a4;Landroidx/paging/a4;Landroidx/recyclerview/widget/v;)V", "", "l", "(I)I", "", "k", "()V", "i", "position", "count", "", "c", "(II)Z", "b", "f", "e", "j", "d", "(II)V", "g", "fromPosition", "toPosition", "h", "", "payload", "a", "(IILjava/lang/Object;)V", "Landroidx/paging/a4;", "Landroidx/recyclerview/widget/v;", "I", "placeholdersBefore", "placeholdersAfter", "storageCount", "placeholdersBeforeState", "placeholdersAfterState", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPlaceholderPaddedListDiffHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/OverlappingListsDiffDispatcher$PlaceholderUsingUpdateCallback\n*L\n1#1,515:1\n210#1:516\n210#1:517\n210#1:518\n210#1:519\n210#1:520\n210#1:521\n210#1:522\n210#1:523\n210#1:524\n210#1:525\n210#1:526\n210#1:527\n*S KotlinDebug\n*F\n+ 1 PlaceholderPaddedListDiffHelper.kt\nandroidx/paging/OverlappingListsDiffDispatcher$PlaceholderUsingUpdateCallback\n*L\n291#1:516\n311#1:517\n319#1:518\n336#1:519\n344#1:520\n359#1:521\n382#1:522\n386#1:523\n412#1:524\n419#1:525\n425#1:526\n429#1:527\n*E\n"})
    private static final class a<T> implements androidx.recyclerview.widget.v {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        public static final C0492a f59584i = new C0492a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f59585j = 1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f59586k = 2;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f59587l = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a4<T> f59588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final a4<T> f59589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final androidx.recyclerview.widget.v f59590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f59591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f59592e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f59593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f59594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f59595h;

        /* JADX INFO: renamed from: androidx.paging.a2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlaceholderPaddedListDiffHelper.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/paging/a2$a$a;", "", "<init>", "()V", "", "UNUSED", "I", "USED_FOR_REMOVAL", "USED_FOR_ADDITION", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0492a {
            private C0492a() {
            }

            public C0492a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(@qd.l a4<T> oldList, @qd.l a4<T> newList, @qd.l androidx.recyclerview.widget.v callback) {
            Intrinsics.p(oldList, "oldList");
            Intrinsics.p(newList, "newList");
            Intrinsics.p(callback, "callback");
            this.f59588a = oldList;
            this.f59589b = newList;
            this.f59590c = callback;
            this.f59591d = oldList.c();
            this.f59592e = oldList.e();
            this.f59593f = oldList.b();
            this.f59594g = 1;
            this.f59595h = 1;
        }

        private final boolean b(int i10, int i11) {
            if (i10 < this.f59593f || this.f59595h == 2) {
                return false;
            }
            int iMin = Math.min(i11, this.f59592e);
            if (iMin > 0) {
                this.f59595h = 3;
                this.f59590c.a(this.f59591d + i10, iMin, i0.PLACEHOLDER_TO_ITEM);
                this.f59592e -= iMin;
            }
            int i12 = i11 - iMin;
            if (i12 <= 0) {
                return true;
            }
            this.f59590c.d(i10 + iMin + this.f59591d, i12);
            return true;
        }

        private final boolean c(int i10, int i11) {
            if (i10 > 0 || this.f59594g == 2) {
                return false;
            }
            int iMin = Math.min(i11, this.f59591d);
            if (iMin > 0) {
                this.f59594g = 3;
                this.f59590c.a((0 - iMin) + this.f59591d, iMin, i0.PLACEHOLDER_TO_ITEM);
                this.f59591d -= iMin;
            }
            int i12 = i11 - iMin;
            if (i12 <= 0) {
                return true;
            }
            this.f59590c.d(this.f59591d, i12);
            return true;
        }

        private final boolean e(int i10, int i11) {
            if (i10 + i11 < this.f59593f || this.f59595h == 3) {
                return false;
            }
            int iMin = Math.min(this.f59589b.e() - this.f59592e, i11);
            int i12 = iMin >= 0 ? iMin : 0;
            int i13 = i11 - i12;
            if (i12 > 0) {
                this.f59595h = 2;
                this.f59590c.a(this.f59591d + i10, i12, i0.ITEM_TO_PLACEHOLDER);
                this.f59592e += i12;
            }
            if (i13 <= 0) {
                return true;
            }
            this.f59590c.g(i10 + i12 + this.f59591d, i13);
            return true;
        }

        private final boolean f(int i10, int i11) {
            if (i10 > 0 || this.f59594g == 3) {
                return false;
            }
            int iMin = Math.min(this.f59589b.c() - this.f59591d, i11);
            int i12 = iMin >= 0 ? iMin : 0;
            int i13 = i11 - i12;
            if (i13 > 0) {
                this.f59590c.g(this.f59591d, i13);
            }
            if (i12 <= 0) {
                return true;
            }
            this.f59594g = 2;
            this.f59590c.a(this.f59591d, i12, i0.ITEM_TO_PLACEHOLDER);
            this.f59591d += i12;
            return true;
        }

        private final void i() {
            int iMin = Math.min(this.f59588a.c(), this.f59591d);
            int iC = this.f59589b.c() - this.f59591d;
            if (iC > 0) {
                if (iMin > 0) {
                    this.f59590c.a(0, iMin, i0.PLACEHOLDER_POSITION_CHANGE);
                }
                this.f59590c.d(0, iC);
            } else if (iC < 0) {
                this.f59590c.g(0, -iC);
                int i10 = iMin + iC;
                if (i10 > 0) {
                    this.f59590c.a(0, i10, i0.PLACEHOLDER_POSITION_CHANGE);
                }
            }
            this.f59591d = this.f59589b.c();
        }

        private final void k() {
            int iMin = Math.min(this.f59588a.e(), this.f59592e);
            int iE = this.f59589b.e();
            int i10 = this.f59592e;
            int i11 = iE - i10;
            int i12 = this.f59591d + this.f59593f + i10;
            int i13 = i12 - iMin;
            boolean z10 = i13 != this.f59588a.m() - iMin;
            if (i11 > 0) {
                this.f59590c.d(i12, i11);
            } else if (i11 < 0) {
                this.f59590c.g(i12 + i11, -i11);
                iMin += i11;
            }
            if (iMin > 0 && z10) {
                this.f59590c.a(i13, iMin, i0.PLACEHOLDER_POSITION_CHANGE);
            }
            this.f59592e = this.f59589b.e();
        }

        private final int l(int i10) {
            return i10 + this.f59591d;
        }

        @Override // androidx.recyclerview.widget.v
        public void a(int i10, int i11, @qd.m Object obj) {
            this.f59590c.a(i10 + this.f59591d, i11, obj);
        }

        @Override // androidx.recyclerview.widget.v
        public void d(int i10, int i11) {
            if (!b(i10, i11) && !c(i10, i11)) {
                this.f59590c.d(i10 + this.f59591d, i11);
            }
            this.f59593f += i11;
        }

        @Override // androidx.recyclerview.widget.v
        public void g(int i10, int i11) {
            if (!e(i10, i11) && !f(i10, i11)) {
                this.f59590c.g(i10 + this.f59591d, i11);
            }
            this.f59593f -= i11;
        }

        @Override // androidx.recyclerview.widget.v
        public void h(int i10, int i11) {
            androidx.recyclerview.widget.v vVar = this.f59590c;
            int i12 = this.f59591d;
            vVar.h(i10 + i12, i11 + i12);
        }

        public final void j() {
            i();
            k();
        }
    }

    private a2() {
    }

    public final <T> void a(@qd.l a4<T> oldList, @qd.l a4<T> newList, @qd.l androidx.recyclerview.widget.v callback, @qd.l z3 diffResult) {
        Intrinsics.p(oldList, "oldList");
        Intrinsics.p(newList, "newList");
        Intrinsics.p(callback, "callback");
        Intrinsics.p(diffResult, "diffResult");
        a aVar = new a(oldList, newList, callback);
        diffResult.a().d(aVar);
        aVar.j();
    }
}