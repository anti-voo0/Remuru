package androidx.paging;

import androidx.paging.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b'\u0018\u0000 /*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003:\u000501234B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0080@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\b\u001a\u00020\u000fH\u0081@¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0018\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u001d*\u00020\u00012\u001e\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f0\u001e¢\u0006\u0004\b!\u0010\"J=\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u001d*\u00020\u00012\u001e\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u001f0#¢\u0006\u0004\b$\u0010%J1\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u001d*\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e¢\u0006\u0004\b&\u0010\"J1\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\b\b\u0001\u0010\u001d*\u00020\u00012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b'\u0010%R \u0010.\u001a\u00020(8\u0010X\u0090D¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010\u0006\u001a\u0004\b+\u0010,¨\u00065"}, d2 = {"Landroidx/paging/f4;", "", "T", "Landroidx/paging/d0;", "", "<init>", "()V", "Landroidx/paging/f4$e;", "params", "Landroidx/paging/d0$a;", "I", "(Landroidx/paging/f4$e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/d0$f;", "p", "(Landroidx/paging/d0$f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/f4$c;", "H", "(Landroidx/paging/f4$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/f4$b;", "callback", "", "G", "(Landroidx/paging/f4$c;Landroidx/paging/f4$b;)V", "Landroidx/paging/f4$d;", "J", "(Landroidx/paging/f4$e;Landroidx/paging/f4$d;)V", "item", "E", "(Ljava/lang/Object;)Ljava/lang/Integer;", "V", "Li/a;", "", "function", "N", "(Li/a;)Landroidx/paging/f4;", "Lkotlin/Function1;", "O", "(Lkotlin/jvm/functions/Function1;)Landroidx/paging/f4;", "K", "L", "", "f", "Z", "n", "()Z", "F", "isContiguous", "g", "c", "e", "b", "d", "a", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "PositionalDataSource is deprecated and has been replaced by PagingSource", replaceWith = @ReplaceWith(expression = "PagingSource<Int, T>", imports = {"androidx.paging.PagingSource"}))
@SourceDebugExtension({"SMAP\nPositionalDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PositionalDataSource.jvmAndAndroid.kt\nandroidx/paging/PositionalDataSource\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,483:1\n351#2,11:484\n351#2,11:495\n1563#3:506\n1634#3,3:507\n1563#3:510\n1634#3,3:511\n*S KotlinDebug\n*F\n+ 1 PositionalDataSource.jvmAndAndroid.kt\nandroidx/paging/PositionalDataSource\n*L\n334#1:484,11\n403#1:495,11\n477#1:506\n477#1:507,3\n481#1:510\n481#1:511,3\n*E\n"})
public abstract class f4<T> extends d0<Integer, T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f60088g = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f60089f;

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/paging/f4$a;", "", "<init>", "()V", "Landroidx/paging/f4$c;", "params", "", "totalCount", "a", "(Landroidx/paging/f4$c;I)I", "initialLoadPosition", "b", "(Landroidx/paging/f4$c;II)I", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final int a(@qd.l c params, int i10) {
            Intrinsics.p(params, "params");
            int i11 = params.f60090a;
            int i12 = params.f60091b;
            int i13 = params.f60092c;
            return Math.max(0, Math.min(((((i10 - i12) + i13) - 1) / i13) * i13, (i11 / i13) * i13));
        }

        @JvmStatic
        public final int b(@qd.l c params, int i10, int i11) {
            Intrinsics.p(params, "params");
            return Math.min(i11 - i10, params.f60091b);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\u000b\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/f4$b;", "T", "", "<init>", "()V", "", "data", "", "position", "totalCount", "", "b", "(Ljava/util/List;II)V", "a", "(Ljava/util/List;I)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class b<T> {
        public abstract void a(@qd.l List<? extends T> list, int i10);

        public abstract void b(@qd.l List<? extends T> list, int i10, int i11);
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/paging/f4$c;", "", "", "requestedStartPosition", "requestedLoadSize", "pageSize", "", "placeholdersEnabled", "<init>", "(IIIZ)V", "a", "I", "b", "c", "d", "Z", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPositionalDataSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PositionalDataSource.jvmAndAndroid.kt\nandroidx/paging/PositionalDataSource$LoadInitialParams\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,483:1\n1#2:484\n*E\n"})
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f60090a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f60091b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JvmField
        public final int f60092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @JvmField
        public final boolean f60093d;

        public c(int i10, int i11, int i12, boolean z10) {
            this.f60090a = i10;
            this.f60091b = i11;
            this.f60092c = i12;
            this.f60093d = z10;
            if (i10 < 0) {
                throw new IllegalStateException(android.support.v4.media.a.a("invalid start position: ", i10).toString());
            }
            if (i11 < 0) {
                throw new IllegalStateException(android.support.v4.media.a.a("invalid load size: ", i11).toString());
            }
            if (i12 < 0) {
                throw new IllegalStateException(android.support.v4.media.a.a("invalid page size: ", i12).toString());
            }
        }
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/paging/f4$d;", "T", "", "<init>", "()V", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class d<T> {
        public abstract void a(@qd.l List<? extends T> list);
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/paging/f4$e;", "", "", "startPosition", "loadSize", "<init>", "(II)V", "a", "I", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @JvmField
        public final int f60094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final int f60095b;

        public e(int i10, int i11) {
            this.f60094a = i10;
            this.f60095b = i11;
        }
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"androidx/paging/f4$f", "Landroidx/paging/f4$b;", "Landroidx/paging/f4$c;", "params", "Landroidx/paging/d0$a;", "result", "", "c", "(Landroidx/paging/f4$c;Landroidx/paging/d0$a;)V", "", "data", "", "position", "totalCount", "b", "(Ljava/util/List;II)V", "a", "(Ljava/util/List;I)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f4<T> f60096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<T>> f60097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f60098c;

        /* JADX WARN: Multi-variable type inference failed */
        f(f4<T> f4Var, kotlinx.coroutines.n<? super d0.a<T>> nVar, c cVar) {
            this.f60096a = f4Var;
            this.f60097b = nVar;
            this.f60098c = cVar;
        }

        private final void c(c cVar, d0.a<T> aVar) {
            if (cVar.f60093d) {
                aVar.e(cVar.f60092c);
            }
            kotlinx.coroutines.n<d0.a<T>> nVar = this.f60097b;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(aVar);
        }

        @Override // androidx.paging.f4.b
        public void a(List<? extends T> data, int i10) {
            Intrinsics.p(data, "data");
            if (!this.f60096a.o()) {
                c(this.f60098c, new d0.a<>(data, i10 == 0 ? null : Integer.valueOf(i10), Integer.valueOf(data.size() + i10), i10, Integer.MIN_VALUE));
                return;
            }
            kotlinx.coroutines.n<d0.a<T>> nVar = this.f60097b;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(d0.a.f59872f.b());
        }

        @Override // androidx.paging.f4.b
        public void b(List<? extends T> data, int i10, int i11) {
            Intrinsics.p(data, "data");
            if (!this.f60096a.o()) {
                int size = data.size() + i10;
                c(this.f60098c, new d0.a<>(data, i10 == 0 ? null : Integer.valueOf(i10), size != i11 ? Integer.valueOf(size) : null, i10, (i11 - data.size()) - i10));
            } else {
                kotlinx.coroutines.n<d0.a<T>> nVar = this.f60097b;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(d0.a.f59872f.b());
            }
        }
    }

    /* JADX INFO: compiled from: PositionalDataSource.jvmAndAndroid.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/f4$g", "Landroidx/paging/f4$d;", "", "data", "", "a", "(Ljava/util/List;)V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f60099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f4<T> f60100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<d0.a<T>> f60101c;

        /* JADX WARN: Multi-variable type inference failed */
        g(e eVar, f4<T> f4Var, kotlinx.coroutines.n<? super d0.a<T>> nVar) {
            this.f60099a = eVar;
            this.f60100b = f4Var;
            this.f60101c = nVar;
        }

        @Override // androidx.paging.f4.d
        public void a(List<? extends T> data) {
            Intrinsics.p(data, "data");
            int i10 = this.f60099a.f60094a;
            Integer numValueOf = i10 == 0 ? null : Integer.valueOf(i10);
            if (this.f60100b.o()) {
                kotlinx.coroutines.n<d0.a<T>> nVar = this.f60101c;
                Result.Companion companion = Result.f107742b;
                nVar.resumeWith(d0.a.f59872f.b());
            } else {
                kotlinx.coroutines.n<d0.a<T>> nVar2 = this.f60101c;
                Result.Companion companion2 = Result.f107742b;
                nVar2.resumeWith(new d0.a(data, numValueOf, Integer.valueOf(data.size() + this.f60099a.f60094a), 0, 0, 24, null));
            }
        }
    }

    public f4() {
        super(d0.e.POSITIONAL);
    }

    @JvmStatic
    public static final int C(@qd.l c cVar, int i10) {
        return f60088g.a(cVar, i10);
    }

    @JvmStatic
    public static final int D(@qd.l c cVar, int i10, int i11) {
        return f60088g.b(cVar, i10, i11);
    }

    public static /* synthetic */ void F() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object I(e eVar, Continuation<? super d0.a<T>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        J(eVar, new g(eVar, this, pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List M(Function1 function1, List list) {
        Intrinsics.m(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(i.a aVar, List list) {
        Intrinsics.m(list);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.apply(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List w(Function1 function1, List list) {
        Intrinsics.m(list);
        return (List) function1.invoke(list);
    }

    @qd.l
    public final Integer E(@qd.l T item) {
        Intrinsics.p(item, "item");
        throw new IllegalStateException("Cannot get key by item in positionalDataSource");
    }

    @androidx.annotation.n1
    public abstract void G(@qd.l c cVar, @qd.l b<T> bVar);

    @qd.m
    @androidx.annotation.m1
    public final Object H(@qd.l c cVar, @qd.l Continuation<? super d0.a<T>> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        G(cVar, new f(this, pVar, cVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @androidx.annotation.n1
    public abstract void J(@qd.l e eVar, @qd.l d<T> dVar);

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final <V> f4<V> q(@qd.l final i.a<T, V> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.d4
            @Override // i.a
            public final Object apply(Object obj) {
                return f4.s(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final <V> f4<V> r(@qd.l final Function1<? super T, ? extends V> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.e4
            @Override // i.a
            public final Object apply(Object obj) {
                return f4.M(function, (List) obj);
            }
        });
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final <V> f4<V> u(@qd.l i.a<List<T>, List<V>> function) {
        Intrinsics.p(function, "function");
        return new o5(this, function);
    }

    @Override // androidx.paging.d0
    @qd.l
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final <V> f4<V> v(@qd.l final Function1<? super List<? extends T>, ? extends List<? extends V>> function) {
        Intrinsics.p(function, "function");
        return u(new i.a() { // from class: androidx.paging.c4
            @Override // i.a
            public final Object apply(Object obj) {
                return f4.w(function, (List) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.paging.d0
    public /* bridge */ /* synthetic */ Integer h(Object obj) {
        E(obj);
        throw null;
    }

    @Override // androidx.paging.d0
    public boolean n() {
        return this.f60089f;
    }

    @Override // androidx.paging.d0
    @qd.m
    public final Object p(@qd.l d0.f<Integer> fVar, @qd.l Continuation<? super d0.a<T>> continuation) {
        if (fVar.e() != r1.REFRESH) {
            Object objB = fVar.b();
            Intrinsics.m(objB);
            int iIntValue = ((Number) objB).intValue();
            int iC = fVar.c();
            if (fVar.e() == r1.PREPEND) {
                iC = Math.min(iC, iIntValue);
                iIntValue -= iC;
            }
            return I(new e(iIntValue, iC), continuation);
        }
        int iA = fVar.a();
        int iMax = 0;
        if (fVar.b() != null) {
            int iIntValue2 = ((Number) fVar.b()).intValue();
            if (fVar.d()) {
                iA = Math.max(iA / fVar.c(), 2) * fVar.c();
                iMax = Math.max(0, fVar.c() * ((iIntValue2 - (iA / 2)) / fVar.c()));
            } else {
                iMax = Math.max(0, iIntValue2 - (iA / 2));
            }
        }
        return H(new c(iMax, iA, fVar.c(), fVar.d()), continuation);
    }
}