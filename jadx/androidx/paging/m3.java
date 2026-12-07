package androidx.paging;

import androidx.annotation.c1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PagingDataEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Landroidx/paging/m3;", "", "T", "<init>", "()V", "d", "a", "e", "c", "b", "Landroidx/paging/m3$a;", "Landroidx/paging/m3$b;", "Landroidx/paging/m3$c;", "Landroidx/paging/m3$d;", "Landroidx/paging/m3$e;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class m3<T> {

    /* JADX INFO: compiled from: PagingDataEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, d2 = {"Landroidx/paging/m3$a;", "", "T", "Landroidx/paging/m3;", "", "startIndex", "", "inserted", "newPlaceholdersAfter", "oldPlaceholdersAfter", "<init>", "(ILjava/util/List;II)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "d", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> extends m3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<T> f60357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60358c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f60359d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a(int i10, @qd.l List<? extends T> inserted, int i11, int i12) {
            super(null);
            Intrinsics.p(inserted, "inserted");
            this.f60356a = i10;
            this.f60357b = inserted;
            this.f60358c = i11;
            this.f60359d = i12;
        }

        @qd.l
        public final List<T> a() {
            return this.f60357b;
        }

        public final int b() {
            return this.f60358c;
        }

        public final int c() {
            return this.f60359d;
        }

        public final int d() {
            return this.f60356a;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f60356a == aVar.f60356a && Intrinsics.g(this.f60357b, aVar.f60357b) && this.f60358c == aVar.f60358c && this.f60359d == aVar.f60359d;
        }

        public int hashCode() {
            return Integer.hashCode(this.f60359d) + Integer.hashCode(this.f60358c) + this.f60357b.hashCode() + Integer.hashCode(this.f60356a);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Append loaded ");
            sb2.append(this.f60357b.size());
            sb2.append(" items (\n                    |   startIndex: ");
            sb2.append(this.f60356a);
            sb2.append("\n                    |   first item: ");
            sb2.append(CollectionsKt.L2(this.f60357b));
            sb2.append("\n                    |   last item: ");
            sb2.append(CollectionsKt.A3(this.f60357b));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f60358c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            return StringsKt.x(android.support.v4.media.b.a(sb2, this.f60359d, "\n                    |)\n                    |"), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PagingDataEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Landroidx/paging/m3$b;", "", "T", "Landroidx/paging/m3;", "", "startIndex", "dropCount", "newPlaceholdersAfter", "oldPlaceholdersAfter", "<init>", "(IIII)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "d", "b", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> extends m3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f60363d;

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public b(int i10, int i11, int i12, int i13) {
            super(null);
            this.f60360a = i10;
            this.f60361b = i11;
            this.f60362c = i12;
            this.f60363d = i13;
        }

        public final int a() {
            return this.f60361b;
        }

        public final int b() {
            return this.f60362c;
        }

        public final int c() {
            return this.f60363d;
        }

        public final int d() {
            return this.f60360a;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f60360a == bVar.f60360a && this.f60361b == bVar.f60361b && this.f60362c == bVar.f60362c && this.f60363d == bVar.f60363d;
        }

        public int hashCode() {
            return Integer.hashCode(this.f60363d) + Integer.hashCode(this.f60362c) + Integer.hashCode(this.f60361b) + Integer.hashCode(this.f60360a);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropAppend dropped ");
            sb2.append(this.f60361b);
            sb2.append(" items (\n                    |   startIndex: ");
            sb2.append(this.f60360a);
            sb2.append("\n                    |   dropCount: ");
            sb2.append(this.f60361b);
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f60362c);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            return StringsKt.x(android.support.v4.media.b.a(sb2, this.f60363d, "\n                    |)\n                    |"), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PagingDataEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Landroidx/paging/m3$c;", "", "T", "Landroidx/paging/m3;", "", "dropCount", "newPlaceholdersBefore", "oldPlaceholdersBefore", "<init>", "(III)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> extends m3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f60364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60366c;

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public c(int i10, int i11, int i12) {
            super(null);
            this.f60364a = i10;
            this.f60365b = i11;
            this.f60366c = i12;
        }

        public final int a() {
            return this.f60364a;
        }

        public final int b() {
            return this.f60365b;
        }

        public final int c() {
            return this.f60366c;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f60364a == cVar.f60364a && this.f60365b == cVar.f60365b && this.f60366c == cVar.f60366c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f60366c) + Integer.hashCode(this.f60365b) + Integer.hashCode(this.f60364a);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.DropPrepend dropped ");
            sb2.append(this.f60364a);
            sb2.append(" items (\n                    |   dropCount: ");
            sb2.append(this.f60364a);
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f60365b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            return StringsKt.x(android.support.v4.media.b.a(sb2, this.f60366c, "\n                    |)\n                    |"), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PagingDataEvent.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B'\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Landroidx/paging/m3$d;", "", "T", "Landroidx/paging/m3;", "", "inserted", "", "newPlaceholdersBefore", "oldPlaceholdersBefore", "<init>", "(Ljava/util/List;II)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "c", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> extends m3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<T> f60367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f60368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f60369c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public d(@qd.l List<? extends T> inserted, int i10, int i11) {
            super(null);
            Intrinsics.p(inserted, "inserted");
            this.f60367a = inserted;
            this.f60368b = i10;
            this.f60369c = i11;
        }

        @qd.l
        public final List<T> a() {
            return this.f60367a;
        }

        public final int b() {
            return this.f60368b;
        }

        public final int c() {
            return this.f60369c;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.g(this.f60367a, dVar.f60367a) && this.f60368b == dVar.f60368b && this.f60369c == dVar.f60369c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f60369c) + Integer.hashCode(this.f60368b) + this.f60367a.hashCode();
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("PagingDataEvent.Prepend loaded ");
            sb2.append(this.f60367a.size());
            sb2.append(" items (\n                    |   first item: ");
            sb2.append(CollectionsKt.L2(this.f60367a));
            sb2.append("\n                    |   last item: ");
            sb2.append(CollectionsKt.A3(this.f60367a));
            sb2.append("\n                    |   newPlaceholdersBefore: ");
            sb2.append(this.f60368b);
            sb2.append("\n                    |   oldPlaceholdersBefore: ");
            return StringsKt.x(android.support.v4.media.b.a(sb2, this.f60369c, "\n                    |)\n                    |"), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PagingDataEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B%\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/paging/m3$e;", "", "T", "Landroidx/paging/m3;", "Landroidx/paging/a4;", "newList", "previousList", "<init>", "(Landroidx/paging/a4;Landroidx/paging/a4;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/paging/a4;", "()Landroidx/paging/a4;", "b", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e<T> extends m3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final a4<T> f60370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final a4<T> f60371b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public e(@qd.l a4<T> newList, @qd.l a4<T> previousList) {
            super(null);
            Intrinsics.p(newList, "newList");
            Intrinsics.p(previousList, "previousList");
            this.f60370a = newList;
            this.f60371b = previousList;
        }

        @qd.l
        public final a4<T> a() {
            return this.f60370a;
        }

        @qd.l
        public final a4<T> b() {
            return this.f60371b;
        }

        public boolean equals(@qd.m Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f60370a.c() == eVar.f60370a.c() && this.f60370a.e() == eVar.f60370a.e() && this.f60370a.m() == eVar.f60370a.m() && this.f60370a.b() == eVar.f60370a.b() && this.f60371b.c() == eVar.f60371b.c() && this.f60371b.e() == eVar.f60371b.e() && this.f60371b.m() == eVar.f60371b.m() && this.f60371b.b() == eVar.f60371b.b();
        }

        public int hashCode() {
            return this.f60371b.hashCode() + this.f60370a.hashCode();
        }

        @qd.l
        public String toString() {
            return StringsKt.x("PagingDataEvent.Refresh loaded newList\n                    |   newList (\n                    |       placeholdersBefore: " + this.f60370a.c() + "\n                    |       placeholdersAfter: " + this.f60370a.e() + "\n                    |       size: " + this.f60370a.m() + "\n                    |       dataCount: " + this.f60370a.b() + "\n                    |   )\n                    |   previousList (\n                    |       placeholdersBefore: " + this.f60371b.c() + "\n                    |       placeholdersAfter: " + this.f60371b.e() + "\n                    |       size: " + this.f60371b.m() + "\n                    |       dataCount: " + this.f60371b.b() + "\n                    |   )\n                    |", null, 1, null);
        }
    }

    public /* synthetic */ m3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private m3() {
    }
}