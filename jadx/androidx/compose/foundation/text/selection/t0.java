package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

/* JADX INFO: compiled from: Selectable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b!\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\"\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b(\u0010 R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/t0;", "", "Landroidx/compose/foundation/text/selection/g2;", "builder", "", "m", "(Landroidx/compose/foundation/text/selection/g2;)V", "Landroidx/compose/foundation/text/selection/w0;", "l", "()Landroidx/compose/foundation/text/selection/w0;", "selection", "", "isStartHandle", "Lo0/g;", "h", "(Landroidx/compose/foundation/text/selection/w0;Z)J", "Landroidx/compose/ui/layout/j0;", "O", "()Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/text/m4;", "g", "()Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/f;", "b", "()Landroidx/compose/ui/text/f;", "", "offset", "Lo0/j;", "f", "(I)Lo0/j;", "", "c", "(I)F", "d", "j", "Landroidx/compose/ui/text/t4;", "n", "(I)J", "i", "()I", "a", "", "k", "()J", "selectableId", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t0 {
    @qd.m
    androidx.compose.ui.layout.j0 O();

    float a(int i10);

    @qd.l
    androidx.compose.ui.text.f b();

    float c(int i10);

    float d(int i10);

    @qd.l
    o0.j f(int i10);

    @qd.m
    androidx.compose.ui.text.m4 g();

    long h(@qd.l w0 w0Var, boolean z10);

    int i();

    float j(int i10);

    long k();

    @qd.m
    w0 l();

    void m(@qd.l g2 g2Var);

    long n(int i10);
}