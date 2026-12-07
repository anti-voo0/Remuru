package coil3.network;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
@j4.b
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \r2\u00020\u0001:\u0003\t\u000f\rJ(\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\t\u0010\nJ2\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcoil3/network/c;", "", "Lcoil3/network/q;", "cacheResponse", "Lcoil3/network/o;", "networkRequest", "Lcoil3/request/p;", "options", "Lcoil3/network/c$b;", "b", "(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networkResponse", "Lcoil3/network/c$c;", "a", "(Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lcoil3/request/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f69290a = a.f69292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final c f69291b = new coil3.network.internal.a();

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lcoil3/network/c$a;", "", "<init>", "()V", "Lcoil3/network/c;", "DEFAULT", "Lcoil3/network/c;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f69292a = new a();

        private a() {
        }
    }

    @qd.m
    Object a(@qd.m q qVar, @qd.l o oVar, @qd.l q qVar2, @qd.l coil3.request.p pVar, @qd.l Continuation<? super C0695c> continuation);

    @qd.m
    Object b(@qd.l q qVar, @qd.l o oVar, @qd.l coil3.request.p pVar, @qd.l Continuation<? super b> continuation);

    /* JADX INFO: renamed from: coil3.network.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0012¢\u0006\u0004\b\u0004\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcoil3/network/c$c;", "", "Lcoil3/network/q;", "response", "<init>", "(Lcoil3/network/q;)V", "()V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lcoil3/network/q;", "()Lcoil3/network/q;", "b", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0695c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f69295b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final C0695c f69296c = new C0695c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final q f69297a;

        /* JADX INFO: renamed from: coil3.network.c$c$a */
        /* JADX INFO: compiled from: CacheStrategy.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/network/c$c$a;", "", "<init>", "()V", "Lcoil3/network/c$c;", "DISABLED", "Lcoil3/network/c$c;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public C0695c(@qd.l q qVar) {
            this.f69297a = qVar;
        }

        @qd.m
        public final q a() {
            return this.f69297a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0695c) && Intrinsics.g(this.f69297a, ((C0695c) obj).f69297a);
        }

        public int hashCode() {
            q qVar = this.f69297a;
            if (qVar != null) {
                return qVar.hashCode();
            }
            return 0;
        }

        @qd.l
        public String toString() {
            return "WriteResult(response=" + this.f69297a + ')';
        }

        private C0695c() {
            this.f69297a = null;
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcoil3/network/c$b;", "", "Lcoil3/network/o;", "request", "<init>", "(Lcoil3/network/o;)V", "Lcoil3/network/q;", "response", "(Lcoil3/network/q;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lcoil3/network/o;", "()Lcoil3/network/o;", "b", "Lcoil3/network/q;", "()Lcoil3/network/q;", "coil-network-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final o f69293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final q f69294b;

        public b(@qd.l o oVar) {
            this.f69293a = oVar;
            this.f69294b = null;
        }

        @qd.m
        public final o a() {
            return this.f69293a;
        }

        @qd.m
        public final q b() {
            return this.f69294b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f69293a, bVar.f69293a) && Intrinsics.g(this.f69294b, bVar.f69294b);
        }

        public int hashCode() {
            o oVar = this.f69293a;
            int iHashCode = (oVar != null ? oVar.hashCode() : 0) * 31;
            q qVar = this.f69294b;
            return iHashCode + (qVar != null ? qVar.hashCode() : 0);
        }

        @qd.l
        public String toString() {
            return "ReadResult(request=" + this.f69293a + ", response=" + this.f69294b + ')';
        }

        public b(@qd.l q qVar) {
            this.f69293a = null;
            this.f69294b = qVar;
        }
    }
}