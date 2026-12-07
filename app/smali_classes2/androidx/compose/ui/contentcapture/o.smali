.class public interface abstract Landroidx/compose/ui/contentcapture/o;
.super Ljava/lang/Object;
.source "ContentCaptureSessionWrapper.android.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0016\n\u0002\u0008\u0006\n\u0002\u0010\r\n\u0002\u0008\u0004\u0008g\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\"\u0010\u0016\u001a\u00020\u000e2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000c0\u0013\u00a2\u0006\u0002\u0008\u0014H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00042\u0008\u0010 \u001a\u0004\u0018\u00010\u001fH&\u00a2\u0006\u0004\u0008!\u0010\"\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006#\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/contentcapture/o;",
        "",
        "",
        "virtualChildId",
        "Landroid/view/autofill/AutofillId;",
        "a",
        "(J)Landroid/view/autofill/AutofillId;",
        "parentId",
        "virtualId",
        "Landroidx/compose/ui/platform/coreshims/e;",
        "d",
        "(Landroid/view/autofill/AutofillId;J)Landroidx/compose/ui/platform/coreshims/e;",
        "Landroid/view/ViewStructure;",
        "node",
        "",
        "f",
        "(Landroid/view/ViewStructure;)V",
        "flush",
        "()V",
        "",
        "Lkotlin/jvm/JvmSuppressWildcards;",
        "appearedNodes",
        "c",
        "(Ljava/util/List;)V",
        "",
        "virtualIds",
        "g",
        "([J)V",
        "id",
        "e",
        "(Landroid/view/autofill/AutofillId;)V",
        "",
        "text",
        "b",
        "(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract a(J)Landroid/view/autofill/AutofillId;
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract b(Landroid/view/autofill/AutofillId;Ljava/lang/CharSequence;)V
    .param p1    # Landroid/view/autofill/AutofillId;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param
.end method

.method public abstract c(Ljava/util/List;)V
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/view/ViewStructure;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract d(Landroid/view/autofill/AutofillId;J)Landroidx/compose/ui/platform/coreshims/e;
    .param p1    # Landroid/view/autofill/AutofillId;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract e(Landroid/view/autofill/AutofillId;)V
    .param p1    # Landroid/view/autofill/AutofillId;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract f(Landroid/view/ViewStructure;)V
    .param p1    # Landroid/view/ViewStructure;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract flush()V
.end method

.method public abstract g([J)V
    .param p1    # [J
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method
