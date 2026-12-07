package v0;

import android.R;
import android.os.Build;
import androidx.compose.ui.i0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import qd.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TextActionModeCallback.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tR\u0011\u0010\f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lv0/b;", "", "", "id", "order", "<init>", "(Ljava/lang/String;III)V", "I", "c", "()I", "d", "e", "titleResource", "Copy", "Paste", "Cut", "SelectAll", "Autofill", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f119197id;
    private final int order;
    public static final b Copy = new b("Copy", 0, R.id.copy, 0);
    public static final b Paste = new b("Paste", 1, R.id.paste, 1);
    public static final b Cut = new b("Cut", 2, R.id.cut, 2);
    public static final b SelectAll = new b("SelectAll", 3, R.id.selectAll, 3);
    public static final b Autofill = new b("Autofill", 4, R.id.autofill, 4);

    /* JADX INFO: compiled from: TextActionModeCallback.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f119198a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.Copy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.Paste.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.Cut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.SelectAll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.Autofill.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f119198a = iArr;
        }
    }

    static {
        b[] bVarArrA = a();
        $VALUES = bVarArrA;
        $ENTRIES = EnumEntriesKt.c(bVarArrA);
    }

    private b(String str, int i10, int i11, int i12) {
        this.f119197id = i11;
        this.order = i12;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{Copy, Paste, Cut, SelectAll, Autofill};
    }

    @l
    public static EnumEntries<b> b() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final int c() {
        return this.f119197id;
    }

    public final int d() {
        return this.order;
    }

    public final int e() {
        int i10 = a.f119198a[ordinal()];
        if (i10 == 1) {
            return R.string.copy;
        }
        if (i10 == 2) {
            return R.string.paste;
        }
        if (i10 == 3) {
            return R.string.cut;
        }
        if (i10 == 4) {
            return R.string.selectAll;
        }
        if (i10 == 5) {
            return Build.VERSION.SDK_INT <= 26 ? i0.c.f33537a : R.string.autofill;
        }
        throw new NoWhenBranchMatchedException();
    }
}