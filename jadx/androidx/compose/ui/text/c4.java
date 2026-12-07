package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringAnnotation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/c4;", "Landroidx/compose/ui/text/f$a;", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c4 implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f36328a;

    private /* synthetic */ c4(String str) {
        this.f36328a = str;
    }

    public static final /* synthetic */ c4 a(String str) {
        return new c4(str);
    }

    @qd.l
    public static String b(@qd.l String str) {
        return str;
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof c4) && Intrinsics.g(str, ((c4) obj).f36328a);
    }

    public static final boolean d(String str, String str2) {
        return Intrinsics.g(str, str2);
    }

    public static int f(String str) {
        return str.hashCode();
    }

    public static String g(String str) {
        return a0.c.a("StringAnnotation(value=", str, ')');
    }

    @qd.l
    public final String e() {
        return this.f36328a;
    }

    public boolean equals(Object obj) {
        return c(this.f36328a, obj);
    }

    public final /* synthetic */ String h() {
        return this.f36328a;
    }

    public int hashCode() {
        return this.f36328a.hashCode();
    }

    public String toString() {
        return g(this.f36328a);
    }
}