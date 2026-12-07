package androidx.compose.foundation.text.contextmenu.internal;

import android.R;
import android.app.RemoteAction;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.textclassifier.TextClassification;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/q1;", "", "<init>", "()V", "Landroid/view/Menu;", "menu", "", "orderId", "Landroid/content/Context;", "context", "Landroid/view/textclassifier/TextClassification;", "textClassification", "index", "", "e", "(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;I)V", "", "isPrimary", "Landroid/app/RemoteAction;", "remoteAction", "f", "(Landroid/view/Menu;ILandroid/content/Context;ZLandroid/app/RemoteAction;)V", "c", "(Landroid/view/Menu;ILandroid/content/Context;Landroid/view/textclassifier/TextClassification;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q1 f13340a = new q1();

    private q1() {
    }

    public static /* synthetic */ boolean a(RemoteAction remoteAction, MenuItem menuItem) {
        g(remoteAction, menuItem);
        return true;
    }

    public static /* synthetic */ boolean b(Context context, TextClassification textClassification, MenuItem menuItem) {
        d(context, textClassification, menuItem);
        return true;
    }

    private static final boolean d(Context context, TextClassification textClassification, MenuItem menuItem) {
        z0.f13361a.a(context, textClassification);
        return true;
    }

    private static final boolean g(RemoteAction remoteAction, MenuItem menuItem) {
        z0.f13361a.b(remoteAction.getActionIntent());
        return true;
    }

    public final void c(@qd.l Menu menu, int i10, @qd.l final Context context, @qd.l final TextClassification textClassification) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, R.id.textAssist, i10, textClassification.getLabel());
        menuItemAdd.setShowAsAction(2);
        menuItemAdd.setIcon(textClassification.getIcon());
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: androidx.compose.foundation.text.contextmenu.internal.o1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                q1.b(context, textClassification, menuItem);
                return true;
            }
        });
    }

    public final void e(@qd.l Menu menu, int i10, @qd.l Context context, @qd.l TextClassification textClassification, int i11) {
        if (i11 < 0) {
            c(menu, i10, context, textClassification);
        } else {
            f(menu, i10, context, i11 == 0, (RemoteAction) a1.a(textClassification).get(i11));
        }
    }

    public final void f(@qd.l Menu menu, int i10, @qd.l Context context, boolean z10, @qd.l final RemoteAction remoteAction) {
        MenuItem menuItemAdd = menu.add(R.id.textAssist, z10 ? 16908353 : 0, i10, remoteAction.getTitle());
        menuItemAdd.setShowAsAction(z10 ? 2 : 0);
        if (z10 || b1.a(remoteAction)) {
            menuItemAdd.setIcon(remoteAction.getIcon().loadDrawable(context));
        }
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: androidx.compose.foundation.text.contextmenu.internal.p1
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                q1.a(remoteAction, menuItem);
                return true;
            }
        });
    }
}