package androidx.compose.ui.text.platform;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: AndroidStringDelegate.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/platform/l;", "Landroidx/compose/ui/text/a1;", "<init>", "()V", "", "string", "La1/d;", "locale", "b", "(Ljava/lang/String;La1/d;)Ljava/lang/String;", "a", "c", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAndroidStringDelegate.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidStringDelegate.android.kt\nandroidx/compose/ui/text/platform/AndroidStringDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,40:1\n1#2:41\n*E\n"})
public final class l implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f36942a = 0;

    @Override // androidx.compose.ui.text.a1
    @qd.l
    public String a(@qd.l String str, @qd.l a1.d dVar) {
        String lowerCase = str.toLowerCase(dVar.b());
        Intrinsics.o(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // androidx.compose.ui.text.a1
    @qd.l
    public String b(@qd.l String str, @qd.l a1.d dVar) {
        String upperCase = str.toUpperCase(dVar.b());
        Intrinsics.o(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // androidx.compose.ui.text.a1
    @qd.l
    public String c(@qd.l String str, @qd.l a1.d dVar) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb2.append((Object) (Character.isLowerCase(cCharAt) ? CharsKt.v(cCharAt, dVar.b()) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        Intrinsics.o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    @Override // androidx.compose.ui.text.a1
    @qd.l
    public String d(@qd.l String str, @qd.l a1.d dVar) {
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) CharsKt.t(str.charAt(0), dVar.b()));
        String strSubstring = str.substring(1);
        Intrinsics.o(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        return sb2.toString();
    }
}