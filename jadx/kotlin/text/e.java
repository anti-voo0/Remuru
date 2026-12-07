package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0010\u000e\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0016\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, d2 = {"Lkotlin/text/e;", "", "", "", "string", "<init>", "(Ljava/lang/CharSequence;)V", "", "hasNext", "()Z", "a", "()Ljava/lang/String;", "Ljava/lang/CharSequence;", "", "b", "I", "state", "c", "tokenStartIndex", "d", "delimiterStartIndex", "e", "delimiterLength", "f", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class e implements Iterator<String>, KMappedMarker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final a f108813f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final int f108814g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final int f108815h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final int f108816i = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f108817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f108818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f108819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f108820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f108821e;

    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lkotlin/text/e$a;", "", "<init>", "()V", "", "UNKNOWN", "I", "HAS_NEXT", "EXHAUSTED", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e(@qd.l CharSequence string) {
        Intrinsics.p(string, "string");
        this.f108817a = string;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f108818b = 0;
        int i10 = this.f108820d;
        int i11 = this.f108819c;
        this.f108819c = this.f108821e + i10;
        return this.f108817a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f108818b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f108821e < 0) {
            this.f108818b = 2;
            return false;
        }
        int length = this.f108817a.length();
        int length2 = this.f108817a.length();
        for (int i13 = this.f108819c; i13 < length2; i13++) {
            char cCharAt = this.f108817a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f108817a.length() && this.f108817a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f108818b = 1;
                this.f108821e = i10;
                this.f108820d = length;
                return true;
            }
        }
        i10 = -1;
        this.f108818b = 1;
        this.f108821e = i10;
        this.f108820d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}