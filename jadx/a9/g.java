package a9;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MessageEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"La9/g;", "", "<init>", "()V", "c", "b", "d", "a", "La9/g$a;", "La9/g$b;", "La9/g$c;", "La9/g$d;", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f107a = 0;

    /* JADX INFO: compiled from: MessageEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"La9/g$a;", "La9/g;", "La9/a;", "message", "<init>", "(La9/a;)V", "a", "()La9/a;", "b", "(La9/a;)La9/g$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La9/a;", "d", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f108c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final a9.a f109b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@l a9.a message) {
            super(null);
            Intrinsics.p(message, "message");
            this.f109b = message;
        }

        public static /* synthetic */ a c(a aVar, a9.a aVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aVar2 = aVar.f109b;
            }
            return aVar.b(aVar2);
        }

        @l
        public final a9.a a() {
            return this.f109b;
        }

        @l
        public final a b(@l a9.a message) {
            Intrinsics.p(message, "message");
            return new a(message);
        }

        @l
        public final a9.a d() {
            return this.f109b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.g(this.f109b, ((a) obj).f109b);
        }

        public int hashCode() {
            return this.f109b.hashCode();
        }

        @l
        public String toString() {
            return "CustomMessagePayload(message=" + this.f109b + ")";
        }
    }

    /* JADX INFO: compiled from: MessageEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"La9/g$b;", "La9/g;", "La9/b;", "message", "<init>", "(La9/b;)V", "a", "()La9/b;", "b", "(La9/b;)La9/g$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La9/b;", "d", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f110c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final a9.b f111b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@l a9.b message) {
            super(null);
            Intrinsics.p(message, "message");
            this.f111b = message;
        }

        public static /* synthetic */ b c(b bVar, a9.b bVar2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bVar2 = bVar.f111b;
            }
            return bVar.b(bVar2);
        }

        @l
        public final a9.b a() {
            return this.f111b;
        }

        @l
        public final b b(@l a9.b message) {
            Intrinsics.p(message, "message");
            return new b(message);
        }

        @l
        public final a9.b d() {
            return this.f111b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.g(this.f111b, ((b) obj).f111b);
        }

        public int hashCode() {
            return this.f111b.hashCode();
        }

        @l
        public String toString() {
            return "FileMessagePayload(message=" + this.f111b + ")";
        }
    }

    /* JADX INFO: compiled from: MessageEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"La9/g$c;", "La9/g;", "La9/h;", "message", "<init>", "(La9/h;)V", "a", "()La9/h;", "b", "(La9/h;)La9/g$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La9/h;", "d", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f112c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final h f113b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@l h message) {
            super(null);
            Intrinsics.p(message, "message");
            this.f113b = message;
        }

        public static /* synthetic */ c c(c cVar, h hVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                hVar = cVar.f113b;
            }
            return cVar.b(hVar);
        }

        @l
        public final h a() {
            return this.f113b;
        }

        @l
        public final c b(@l h message) {
            Intrinsics.p(message, "message");
            return new c(message);
        }

        @l
        public final h d() {
            return this.f113b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.g(this.f113b, ((c) obj).f113b);
        }

        public int hashCode() {
            return this.f113b.hashCode();
        }

        @l
        public String toString() {
            return "TextMessagePayload(message=" + this.f113b + ")";
        }
    }

    /* JADX INFO: compiled from: MessageEntity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"La9/g$d;", "La9/g;", "La9/i;", "message", "<init>", "(La9/i;)V", "a", "()La9/i;", "b", "(La9/i;)La9/g$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "La9/i;", "d", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class d extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f114c = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final i f115b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(@l i message) {
            super(null);
            Intrinsics.p(message, "message");
            this.f115b = message;
        }

        public static /* synthetic */ d c(d dVar, i iVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iVar = dVar.f115b;
            }
            return dVar.b(iVar);
        }

        @l
        public final i a() {
            return this.f115b;
        }

        @l
        public final d b(@l i message) {
            Intrinsics.p(message, "message");
            return new d(message);
        }

        @l
        public final i d() {
            return this.f115b;
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.g(this.f115b, ((d) obj).f115b);
        }

        public int hashCode() {
            return this.f115b.hashCode();
        }

        @l
        public String toString() {
            return "VoipMessagePayload(message=" + this.f115b + ")";
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}