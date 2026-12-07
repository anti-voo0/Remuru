.class public abstract Landroidx/compose/ui/node/m;
.super Landroidx/compose/ui/g0$d;
.source "DelegatingNode.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDelegatingNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n1#1,279:1\n240#1,6:280\n240#1,6:286\n240#1,6:306\n240#1,6:312\n240#1,6:318\n240#1,6:324\n240#1,6:330\n57#2,4:292\n57#2,4:302\n83#3:296\n83#3:298\n83#3:300\n64#4:297\n64#4:299\n64#4:301\n*S KotlinDebug\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n44#1:280,6\n61#1:286,6\n249#1:306,6\n260#1:312,6\n266#1:318,6\n270#1:324,6\n276#1:330,6\n90#1:292,4\n187#1:302,4\n112#1:296\n168#1:298\n182#1:300\n112#1:297\n168#1:299\n182#1:301\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0015\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0016\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0014*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0013H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0001H\u0010\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00028\u0000\"\u0008\u0008\u0000\u0010\u0014*\u00020\u00132\u0006\u0010\u0015\u001a\u00028\u0000H\u0004\u00a2\u0006\u0004\u0008\u001e\u0010\u0017J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0013H\u0004\u00a2\u0006\u0004\u0008\u001f\u0010\u001aJ$\u0010\"\u001a\u00020\u00072\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070 H\u0080\u0008\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008$\u0010\u0003J\u000f\u0010%\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008&\u0010\u0003J\u000f\u0010\'\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008\'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008(\u0010\u0003R \u0010.\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u0012\u0004\u0008-\u0010\u0003\u001a\u0004\u0008+\u0010,R$\u00104\u001a\u0004\u0018\u00010\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u0010\u001d\u00a8\u00065"
    }
    d2 = {
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/g0$d;",
        "<init>",
        "()V",
        "",
        "delegateKindSet",
        "delegateNode",
        "",
        "qc",
        "(ILandroidx/compose/ui/g0$d;)V",
        "newKindSet",
        "",
        "recalculateOwner",
        "pc",
        "(IZ)V",
        "Landroidx/compose/ui/node/m1;",
        "coordinator",
        "fc",
        "(Landroidx/compose/ui/node/m1;)V",
        "Landroidx/compose/ui/node/j;",
        "T",
        "delegatableNode",
        "hc",
        "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;",
        "instance",
        "oc",
        "(Landroidx/compose/ui/node/j;)V",
        "owner",
        "Wb",
        "(Landroidx/compose/ui/g0$d;)V",
        "gc",
        "nc",
        "Lkotlin/Function1;",
        "block",
        "ic",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Nb",
        "Tb",
        "Ub",
        "Ob",
        "Sb",
        "p",
        "I",
        "kc",
        "()I",
        "lc",
        "selfKindSet",
        "q",
        "Landroidx/compose/ui/g0$d;",
        "jc",
        "()Landroidx/compose/ui/g0$d;",
        "mc",
        "delegate",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDelegatingNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/NodeKindKt\n*L\n1#1,279:1\n240#1,6:280\n240#1,6:286\n240#1,6:306\n240#1,6:312\n240#1,6:318\n240#1,6:324\n240#1,6:330\n57#2,4:292\n57#2,4:302\n83#3:296\n83#3:298\n83#3:300\n64#4:297\n64#4:299\n64#4:301\n*S KotlinDebug\n*F\n+ 1 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n44#1:280,6\n61#1:286,6\n249#1:306,6\n260#1:312,6\n266#1:318,6\n270#1:324,6\n276#1:330,6\n90#1:292,4\n187#1:302,4\n112#1:296\n168#1:298\n182#1:300\n112#1:297\n168#1:299\n182#1:301\n*E\n"
    }
.end annotation


# static fields
.field public static final r:I = 0x8


# instance fields
.field private final p:I

.field private q:Landroidx/compose/ui/g0$d;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/p1;->g(Landroidx/compose/ui/g0$d;)I

    .line 7
    move-result v0

    .line 8
    iput v0, p0, Landroidx/compose/ui/node/m;->p:I

    .line 10
    return-void
.end method

.method public static synthetic lc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final pc(IZ)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 8
    if-eq v0, p1, :cond_4

    .line 10
    invoke-interface {p0}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 13
    move-result-object v0

    .line 14
    if-ne v0, p0, :cond_0

    .line 16
    invoke-virtual {p0, p1}, Landroidx/compose/ui/g0$d;->Vb(I)V

    .line 19
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_4

    .line 25
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 28
    move-result-object v0

    .line 29
    move-object v1, p0

    .line 30
    :goto_0
    if-eqz v1, :cond_1

    .line 32
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 35
    move-result v2

    .line 36
    or-int/2addr p1, v2

    .line 37
    invoke-virtual {v1, p1}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 40
    if-eq v1, v0, :cond_1

    .line 42
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 45
    move-result-object v1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    if-eqz p2, :cond_2

    .line 49
    if-ne v1, v0, :cond_2

    .line 51
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->h(Landroidx/compose/ui/g0$d;)I

    .line 54
    move-result p1

    .line 55
    invoke-virtual {v0, p1}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 58
    :cond_2
    if-eqz v1, :cond_3

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 63
    move-result-object p2

    .line 64
    if-eqz p2, :cond_3

    .line 66
    invoke-virtual {p2}, Landroidx/compose/ui/g0$d;->yb()I

    .line 69
    move-result p2

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 p2, 0x0

    .line 72
    :goto_1
    or-int/2addr p1, p2

    .line 73
    :goto_2
    if-eqz v1, :cond_4

    .line 75
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 78
    move-result p2

    .line 79
    or-int/2addr p1, p2

    .line 80
    invoke-virtual {v1, p1}, Landroidx/compose/ui/g0$d;->Vb(I)V

    .line 83
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 86
    move-result-object v1

    .line 87
    goto :goto_2

    .line 88
    :cond_4
    return-void
.end method

.method private final qc(ILandroidx/compose/ui/g0$d;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 4
    move-result v0

    .line 5
    and-int/lit8 p1, p1, 0x2

    .line 7
    if-eqz p1, :cond_0

    .line 9
    and-int/lit8 p1, v0, 0x2

    .line 11
    if-eqz p1, :cond_0

    .line 13
    instance-of p1, p0, Landroidx/compose/ui/node/g0;

    .line 15
    if-nez p1, :cond_0

    .line 17
    new-instance p1, Ljava/lang/StringBuilder;

    .line 19
    const-string v0, "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v0, "\nDelegate Node: "

    .line 29
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lu0/a;->i(Ljava/lang/String;)V

    .line 42
    :cond_0
    return-void
.end method


# virtual methods
.method public Nb()V
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/g0$d;->Nb()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 6
    :goto_0
    if-eqz v0, :cond_1

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 15
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Nb()V

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    return-void
.end method

.method public Ob()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Ob()V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-super {p0}, Landroidx/compose/ui/g0$d;->Ob()V

    .line 16
    return-void
.end method

.method public Sb()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/g0$d;->Sb()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 6
    :goto_0
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Sb()V

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public Tb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Tb()V

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-super {p0}, Landroidx/compose/ui/g0$d;->Tb()V

    .line 16
    return-void
.end method

.method public Ub()V
    .locals 1

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/compose/ui/g0$d;->Ub()V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 6
    :goto_0
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Ub()V

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public Wb(Landroidx/compose/ui/g0$d;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/g0$d;->Wb(Landroidx/compose/ui/g0$d;)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 6
    :goto_0
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/ui/g0$d;->Wb(Landroidx/compose/ui/g0$d;)V

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method public fc(Landroidx/compose/ui/node/m1;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/m1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 4
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 6
    :goto_0
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p1}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void
.end method

.method protected final gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;
    .locals 6
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/j;",
            ">(TT;)TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eq v0, p1, :cond_3

    .line 8
    instance-of v2, p1, Landroidx/compose/ui/g0$d;

    .line 10
    if-eqz v2, :cond_0

    .line 12
    move-object v2, p1

    .line 13
    check-cast v2, Landroidx/compose/ui/g0$d;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v2, v1

    .line 17
    :goto_0
    if-eqz v2, :cond_1

    .line 19
    invoke-virtual {v2}, Landroidx/compose/ui/g0$d;->Hb()Landroidx/compose/ui/g0$d;

    .line 22
    move-result-object v1

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 26
    move-result-object v2

    .line 27
    if-ne v0, v2, :cond_2

    .line 29
    invoke-static {v1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    goto :goto_3

    .line 36
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 38
    const-string v0, "Cannot delegate to an already delegated node"

    .line 40
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    throw p1

    .line 44
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const-string v2, "Cannot delegate to an already attached node"

    .line 52
    invoke-static {v2}, Lu0/a;->i(Ljava/lang/String;)V

    .line 55
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v0, v2}, Landroidx/compose/ui/g0$d;->Wb(Landroidx/compose/ui/g0$d;)V

    .line 62
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 65
    move-result v2

    .line 66
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->h(Landroidx/compose/ui/g0$d;)I

    .line 69
    move-result v3

    .line 70
    invoke-virtual {v0, v3}, Landroidx/compose/ui/g0$d;->ac(I)V

    .line 73
    invoke-direct {p0, v3, v0}, Landroidx/compose/ui/node/m;->qc(ILandroidx/compose/ui/g0$d;)V

    .line 76
    iget-object v4, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 78
    invoke-virtual {v0, v4}, Landroidx/compose/ui/g0$d;->Xb(Landroidx/compose/ui/g0$d;)V

    .line 81
    iput-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 83
    invoke-virtual {v0, p0}, Landroidx/compose/ui/g0$d;->cc(Landroidx/compose/ui/g0$d;)V

    .line 86
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 89
    move-result v4

    .line 90
    or-int/2addr v4, v3

    .line 91
    const/4 v5, 0x0

    .line 92
    invoke-direct {p0, v4, v5}, Landroidx/compose/ui/node/m;->pc(IZ)V

    .line 95
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_7

    .line 101
    and-int/lit8 v3, v3, 0x2

    .line 103
    if-eqz v3, :cond_6

    .line 105
    and-int/lit8 v2, v2, 0x2

    .line 107
    if-eqz v2, :cond_5

    .line 109
    goto :goto_1

    .line 110
    :cond_5
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v2}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3, v1}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 125
    invoke-virtual {v2}, Landroidx/compose/ui/node/k1;->K()V

    .line 128
    goto :goto_2

    .line 129
    :cond_6
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Ab()Landroidx/compose/ui/node/m1;

    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p0, v1}, Landroidx/compose/ui/node/m;->fc(Landroidx/compose/ui/node/m1;)V

    .line 136
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Nb()V

    .line 139
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Tb()V

    .line 142
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->a(Landroidx/compose/ui/g0$d;)V

    .line 145
    :cond_7
    :goto_3
    return-object p1
.end method

.method public final hc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;
    .locals 0
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/compose/ui/node/j;",
            ">(TT;)TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 4
    return-object p1
.end method

.method public final ic(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/g0$d;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    :goto_0
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 11
    move-result-object v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    return-void
.end method

.method public final jc()Landroidx/compose/ui/g0$d;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    return-object v0
.end method

.method public final kc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/node/m;->p:I

    .line 3
    return v0
.end method

.method public final mc(Landroidx/compose/ui/g0$d;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/g0$d;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    return-void
.end method

.method protected final nc(Landroidx/compose/ui/node/j;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v2, v1

    .line 5
    :goto_0
    if-eqz v0, :cond_5

    .line 7
    if-ne v0, p1, :cond_4

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-static {v0}, Landroidx/compose/ui/node/p1;->d(Landroidx/compose/ui/g0$d;)V

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Ub()V

    .line 21
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Ob()V

    .line 24
    :cond_0
    invoke-virtual {v0, v0}, Landroidx/compose/ui/g0$d;->Wb(Landroidx/compose/ui/g0$d;)V

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {v0, p1}, Landroidx/compose/ui/g0$d;->Vb(I)V

    .line 31
    if-nez v2, :cond_1

    .line 33
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Landroidx/compose/ui/node/m;->q:Landroidx/compose/ui/g0$d;

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v2, p1}, Landroidx/compose/ui/g0$d;->Xb(Landroidx/compose/ui/g0$d;)V

    .line 47
    :goto_1
    invoke-virtual {v0, v1}, Landroidx/compose/ui/g0$d;->Xb(Landroidx/compose/ui/g0$d;)V

    .line 50
    invoke-virtual {v0, v1}, Landroidx/compose/ui/g0$d;->cc(Landroidx/compose/ui/g0$d;)V

    .line 53
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 56
    move-result p1

    .line 57
    invoke-static {p0}, Landroidx/compose/ui/node/p1;->h(Landroidx/compose/ui/g0$d;)I

    .line 60
    move-result v0

    .line 61
    const/4 v2, 0x1

    .line 62
    invoke-direct {p0, v0, v2}, Landroidx/compose/ui/node/m;->pc(IZ)V

    .line 65
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_3

    .line 71
    and-int/lit8 p1, p1, 0x2

    .line 73
    if-eqz p1, :cond_3

    .line 75
    and-int/lit8 p1, v0, 0x2

    .line 77
    if-eqz p1, :cond_2

    .line 79
    return-void

    .line 80
    :cond_2
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0, v1}, Landroidx/compose/ui/g0$d;->fc(Landroidx/compose/ui/node/m1;)V

    .line 95
    invoke-virtual {p1}, Landroidx/compose/ui/node/k1;->K()V

    .line 98
    :cond_3
    return-void

    .line 99
    :cond_4
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 102
    move-result-object v2

    .line 103
    move-object v3, v2

    .line 104
    move-object v2, v0

    .line 105
    move-object v0, v3

    .line 106
    goto :goto_0

    .line 107
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 109
    new-instance v1, Ljava/lang/StringBuilder;

    .line 111
    const-string v2, "Could not find delegate: "

    .line 113
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    move-result-object p1

    .line 127
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 130
    throw v0
.end method

.method public final oc(Landroidx/compose/ui/node/j;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->nc(Landroidx/compose/ui/node/j;)V

    .line 4
    return-void
.end method
