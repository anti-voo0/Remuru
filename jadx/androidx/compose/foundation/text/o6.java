package androidx.compose.foundation.text;

import android.R;
import androidx.compose.foundation.text.b3;
import androidx.compose.foundation.text.c3;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/o6;", "", "", "key", "Landroidx/compose/foundation/text/c3;", "stringId", "Landroidx/compose/foundation/text/b3;", "drawableId", "<init>", "(Ljava/lang/String;ILjava/lang/Object;II)V", "", "f", "(Landroidx/compose/runtime/h0;I)Ljava/lang/String;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "I", "e", "()I", "b", "Cut", "Copy", "Paste", "SelectAll", "Autofill", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o6 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ o6[] $VALUES;
    public static final o6 Autofill;
    public static final o6 Copy;
    public static final o6 Cut;
    public static final o6 Paste;
    public static final o6 SelectAll;
    private final int drawableId;

    @qd.l
    private final Object key;
    private final int stringId;

    static {
        a0.f fVar = a0.f.f19a;
        Object objC = fVar.c();
        c3.a aVar = c3.f13208b;
        aVar.getClass();
        b3.a aVar2 = b3.f13174b;
        aVar2.getClass();
        Cut = new o6("Cut", 0, objC, R.string.cut, R.attr.actionModeCutDrawable);
        Object objB = fVar.b();
        aVar.getClass();
        aVar2.getClass();
        Copy = new o6("Copy", 1, objB, R.string.copy, R.attr.actionModeCopyDrawable);
        Object objD = fVar.d();
        aVar.getClass();
        aVar2.getClass();
        Paste = new o6("Paste", 2, objD, R.string.paste, R.attr.actionModePasteDrawable);
        Object objE = fVar.e();
        aVar.getClass();
        aVar2.getClass();
        SelectAll = new o6("SelectAll", 3, objE, R.string.selectAll, R.attr.actionModeSelectAllDrawable);
        Object objA = fVar.a();
        int iA = aVar.a();
        aVar2.getClass();
        Autofill = new o6("Autofill", 4, objA, iA, 0);
        o6[] o6VarArrA = a();
        $VALUES = o6VarArrA;
        $ENTRIES = EnumEntriesKt.c(o6VarArrA);
    }

    private o6(String str, int i10, Object obj, int i11, int i12) {
        this.key = obj;
        this.stringId = i11;
        this.drawableId = i12;
    }

    private static final /* synthetic */ o6[] a() {
        return new o6[]{Cut, Copy, Paste, SelectAll, Autofill};
    }

    @qd.l
    public static EnumEntries<o6> c() {
        return $ENTRIES;
    }

    public static o6 valueOf(String str) {
        return (o6) Enum.valueOf(o6.class, str);
    }

    public static o6[] values() {
        return (o6[]) $VALUES.clone();
    }

    public final int b() {
        return this.drawableId;
    }

    @qd.l
    public final Object d() {
        return this.key;
    }

    public final int e() {
        return this.stringId;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 7395, key = 479426150, startOffset = 7345)
    @qd.l
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public final String f(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(479426150, i10, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (CommonContextMenuArea.kt:178)");
        }
        String strA = d3.a(this.stringId, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return strA;
    }
}