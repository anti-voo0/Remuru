package androidx.compose.foundation.text.input;

import androidx.collection.j0;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldLineLimits.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0002\u0082\u0001\u0002\u0005\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/p;", "", "a", "c", "b", "Landroidx/compose/foundation/text/input/p$b;", "Landroidx/compose/foundation/text/input/p$c;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f14624a = a.f14625a;

    /* JADX INFO: compiled from: TextFieldLineLimits.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/p$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/input/p;", "b", "Landroidx/compose/foundation/text/input/p;", "a", "()Landroidx/compose/foundation/text/input/p;", "Default", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14625a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final p f14626b;

        static {
            int i10 = 0;
            f14626b = new b(i10, i10, 3, null);
        }

        private a() {
        }

        @qd.l
        public final p a() {
            return f14626b;
        }
    }

    /* JADX INFO: compiled from: TextFieldLineLimits.kt */
    @z2
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/input/p$b;", "Landroidx/compose/foundation/text/input/p;", "", "minHeightInLines", "maxHeightInLines", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "b", "I", "c", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldLineLimits.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldLineLimits.kt\nandroidx/compose/foundation/text/input/TextFieldLineLimits$MultiLine\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,91:1\n97#2,4:92\n*S KotlinDebug\n*F\n+ 1 TextFieldLineLimits.kt\nandroidx/compose/foundation/text/input/TextFieldLineLimits$MultiLine\n*L\n61#1:92,4\n*E\n"})
    public static final class b implements p {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f14627d = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f14628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f14629c;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            int i10 = 0;
            this(i10, i10, 3, null);
        }

        public final int a() {
            return this.f14629c;
        }

        public final int b() {
            return this.f14628b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f14628b == bVar.f14628b && this.f14629c == bVar.f14629c;
        }

        public int hashCode() {
            return (this.f14628b * 31) + this.f14629c;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("MultiLine(minHeightInLines=");
            sb2.append(this.f14628b);
            sb2.append(", maxHeightInLines=");
            return j0.a(sb2, this.f14629c, ')');
        }

        public b(int i10, int i11) {
            this.f14628b = i10;
            this.f14629c = i11;
            boolean z10 = false;
            if (1 <= i10 && i10 <= i11) {
                z10 = true;
            }
            if (z10) {
                return;
            }
            androidx.compose.foundation.internal.g.g("Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were " + i10 + ", " + i11);
        }

        public /* synthetic */ b(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 1 : i10, (i12 & 2) != 0 ? Integer.MAX_VALUE : i11);
        }
    }

    /* JADX INFO: compiled from: TextFieldLineLimits.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/p$c;", "Landroidx/compose/foundation/text/input/p;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class c implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final c f14630b = new c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f14631c = 0;

        private c() {
        }

        @qd.l
        public String toString() {
            return "TextFieldLineLimits.SingleLine";
        }
    }
}