package androidx.compose.ui.text.font;

import kotlin.Metadata;

/* JADX INFO: compiled from: FontFamilyResolver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/g1;", "", "Landroidx/compose/ui/text/font/y;", "fontFamily", "a", "(Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/font/y;", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "b", "(Landroidx/compose/ui/text/font/v0;)Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "c", "(I)I", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f36413a = a.f36414a;

    /* JADX INFO: compiled from: FontFamilyResolver.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/text/font/g1$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/g1;", "b", "Landroidx/compose/ui/text/font/g1;", "a", "()Landroidx/compose/ui/text/font/g1;", "Default", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f36414a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final g1 f36415b = new C0282a();

        /* JADX INFO: renamed from: androidx.compose.ui.text.font.g1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FontFamilyResolver.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/ui/text/font/g1$a$a", "Landroidx/compose/ui/text/font/g1;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0282a implements g1 {
            C0282a() {
            }
        }

        private a() {
        }

        @qd.l
        public final g1 a() {
            return f36415b;
        }
    }

    @qd.m
    default y a(@qd.m y yVar) {
        return yVar;
    }

    @qd.l
    default v0 b(@qd.l v0 v0Var) {
        return v0Var;
    }

    default int c(int i10) {
        return i10;
    }

    default int d(int i10) {
        return i10;
    }
}