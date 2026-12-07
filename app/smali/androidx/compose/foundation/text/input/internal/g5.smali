.class public final Landroidx/compose/foundation/text/input/internal/g5;
.super Landroidx/compose/ui/node/g1;
.source "TextFieldDecoratorModifier.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/text/input/internal/j6;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000f\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005H\u00c2\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007H\u00c2\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tH\u00c2\u0003\u00a2\u0006\u0004\u0008!\u0010\"J\u0010\u0010#\u001a\u00020\u000bH\u00c2\u0003\u00a2\u0006\u0004\u0008#\u0010$J\u0010\u0010%\u001a\u00020\u000bH\u00c2\u0003\u00a2\u0006\u0004\u0008%\u0010$J\u0010\u0010&\u001a\u00020\u000eH\u00c2\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0010H\u00c2\u0003\u00a2\u0006\u0004\u0008(\u0010)J\u0010\u0010*\u001a\u00020\u000bH\u00c2\u0003\u00a2\u0006\u0004\u0008*\u0010$J\u0010\u0010+\u001a\u00020\u0013H\u00c2\u0003\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010-\u001a\u00020\u000bH\u00c2\u0003\u00a2\u0006\u0004\u0008-\u0010$J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u00c2\u0003\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00080\u00101J\u0017\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0013\u00106\u001a\u00020\u0017*\u000205H\u0016\u00a2\u0006\u0004\u00086\u00107J\u0094\u0001\u00108\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u000b2\u0010\u0008\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u00c6\u0001\u00a2\u0006\u0004\u00088\u00109J\u0010\u0010;\u001a\u00020:H\u00d6\u0001\u00a2\u0006\u0004\u0008;\u0010<J\u0010\u0010>\u001a\u00020=H\u00d6\u0001\u00a2\u0006\u0004\u0008>\u0010?J\u001a\u0010B\u001a\u00020\u000b2\u0008\u0010A\u001a\u0004\u0018\u00010@H\u00d6\u0003\u00a2\u0006\u0004\u0008B\u0010CR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010DR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR\u0014\u0010\u0008\u001a\u00020\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010GR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010HR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010IR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008.\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010LR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010IR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010MR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008#\u0010IR\u001c\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010N\u00a8\u0006O"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/g5;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/text/input/internal/j6;",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/foundation/text/input/c;",
        "filter",
        "",
        "enabled",
        "readOnly",
        "Landroidx/compose/foundation/text/m5;",
        "keyboardOptions",
        "Landroidx/compose/foundation/text/input/f;",
        "keyboardActionHandler",
        "singleLine",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "isPassword",
        "Lkotlinx/coroutines/flow/h0;",
        "",
        "stylusHandwritingTrigger",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V",
        "e",
        "()Landroidx/compose/foundation/text/input/internal/n7;",
        "j",
        "()Landroidx/compose/foundation/text/input/internal/d7;",
        "k",
        "()Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "l",
        "()Landroidx/compose/foundation/text/input/c;",
        "m",
        "()Z",
        "n",
        "p",
        "()Landroidx/compose/foundation/text/m5;",
        "q",
        "()Landroidx/compose/foundation/text/input/f;",
        "r",
        "f",
        "()Landroidx/compose/foundation/interaction/j;",
        "g",
        "h",
        "()Lkotlinx/coroutines/flow/h0;",
        "u",
        "()Landroidx/compose/foundation/text/input/internal/j6;",
        "node",
        "v",
        "(Landroidx/compose/foundation/text/input/internal/j6;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "s",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)Landroidx/compose/foundation/text/input/internal/g5;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "d",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "Landroidx/compose/foundation/text/input/c;",
        "Z",
        "i",
        "Landroidx/compose/foundation/text/m5;",
        "Landroidx/compose/foundation/text/input/f;",
        "Landroidx/compose/foundation/interaction/j;",
        "Lkotlinx/coroutines/flow/h0;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final o:I


# instance fields
.field private final c:Landroidx/compose/foundation/text/input/internal/n7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/text/input/internal/d7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/foundation/text/input/internal/selection/a0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/foundation/text/input/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Z

.field private final h:Z

.field private final i:Landroidx/compose/foundation/text/m5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/foundation/text/input/f;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:Z

.field private final l:Landroidx/compose/foundation/interaction/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Z

.field private final n:Lkotlinx/coroutines/flow/h0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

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

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlinx/coroutines/flow/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/foundation/text/input/c;",
            "ZZ",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Z",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 18
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 20
    iput-boolean p9, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 22
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput-boolean p11, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 26
    iput-object p12, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 28
    return-void
.end method

.method private final e()Landroidx/compose/foundation/text/input/internal/n7;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    return-object v0
.end method

.method private final f()Landroidx/compose/foundation/interaction/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 3
    return-object v0
.end method

.method private final g()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 3
    return v0
.end method

.method private final h()Lkotlinx/coroutines/flow/h0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 3
    return-object v0
.end method

.method private final j()Landroidx/compose/foundation/text/input/internal/d7;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 3
    return-object v0
.end method

.method private final k()Landroidx/compose/foundation/text/input/internal/selection/a0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    return-object v0
.end method

.method private final l()Landroidx/compose/foundation/text/input/c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 3
    return-object v0
.end method

.method private final m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 3
    return v0
.end method

.method private final n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 3
    return v0
.end method

.method private final p()Landroidx/compose/foundation/text/m5;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 3
    return-object v0
.end method

.method private final q()Landroidx/compose/foundation/text/input/f;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 3
    return-object v0
.end method

.method private final r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 3
    return v0
.end method

.method public static t(Landroidx/compose/foundation/text/input/internal/g5;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/internal/g5;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p14, p13, 0x1

    .line 3
    if-eqz p14, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 7
    :cond_0
    and-int/lit8 p14, p13, 0x2

    .line 9
    if-eqz p14, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 13
    :cond_1
    and-int/lit8 p14, p13, 0x4

    .line 15
    if-eqz p14, :cond_2

    .line 17
    iget-object p3, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 19
    :cond_2
    and-int/lit8 p14, p13, 0x8

    .line 21
    if-eqz p14, :cond_3

    .line 23
    iget-object p4, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 25
    :cond_3
    and-int/lit8 p14, p13, 0x10

    .line 27
    if-eqz p14, :cond_4

    .line 29
    iget-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 31
    :cond_4
    and-int/lit8 p14, p13, 0x20

    .line 33
    if-eqz p14, :cond_5

    .line 35
    iget-boolean p6, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 37
    :cond_5
    and-int/lit8 p14, p13, 0x40

    .line 39
    if-eqz p14, :cond_6

    .line 41
    iget-object p7, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 43
    :cond_6
    and-int/lit16 p14, p13, 0x80

    .line 45
    if-eqz p14, :cond_7

    .line 47
    iget-object p8, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 49
    :cond_7
    and-int/lit16 p14, p13, 0x100

    .line 51
    if-eqz p14, :cond_8

    .line 53
    iget-boolean p9, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 55
    :cond_8
    and-int/lit16 p14, p13, 0x200

    .line 57
    if-eqz p14, :cond_9

    .line 59
    iget-object p10, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 61
    :cond_9
    and-int/lit16 p14, p13, 0x400

    .line 63
    if-eqz p14, :cond_a

    .line 65
    iget-boolean p11, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 67
    :cond_a
    and-int/lit16 p13, p13, 0x800

    .line 69
    if-eqz p13, :cond_b

    .line 71
    iget-object p12, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 73
    :cond_b
    move-object p14, p12

    .line 74
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    move-object p12, p10

    .line 78
    move-object p10, p8

    .line 79
    move p8, p6

    .line 80
    move-object p6, p4

    .line 81
    move-object p4, p2

    .line 82
    new-instance p2, Landroidx/compose/foundation/text/input/internal/g5;

    .line 84
    move p13, p11

    .line 85
    move p11, p9

    .line 86
    move-object p9, p7

    .line 87
    move p7, p5

    .line 88
    move-object p5, p3

    .line 89
    move-object p3, p1

    .line 90
    invoke-direct/range {p2 .. p14}, Landroidx/compose/foundation/text/input/internal/g5;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V

    .line 93
    return-object p2
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/g5;->u()Landroidx/compose/foundation/text/input/internal/j6;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/j6;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/input/internal/g5;->v(Landroidx/compose/foundation/text/input/internal/j6;)V

    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/compose/foundation/text/input/internal/g5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/text/input/internal/g5;

    .line 13
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 15
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 26
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 37
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 48
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 56
    return v2

    .line 57
    :cond_5
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 59
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 61
    if-eq v1, v3, :cond_6

    .line 63
    return v2

    .line 64
    :cond_6
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 66
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 68
    if-eq v1, v3, :cond_7

    .line 70
    return v2

    .line 71
    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 73
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 75
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    move-result v1

    .line 79
    if-nez v1, :cond_8

    .line 81
    return v2

    .line 82
    :cond_8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 84
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 86
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_9

    .line 92
    return v2

    .line 93
    :cond_9
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 95
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 97
    if-eq v1, v3, :cond_a

    .line 99
    return v2

    .line 100
    :cond_a
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 102
    iget-object v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 104
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_b

    .line 110
    return v2

    .line 111
    :cond_b
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 113
    iget-boolean v3, p1, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 115
    if-eq v1, v3, :cond_c

    .line 117
    return v2

    .line 118
    :cond_c
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 120
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 122
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    move-result p1

    .line 126
    if-nez p1, :cond_d

    .line 128
    return v2

    .line 129
    :cond_d
    return v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->hashCode()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 12
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    move-result v2

    .line 16
    add-int/2addr v2, v0

    .line 17
    mul-int/2addr v2, v1

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v2

    .line 25
    mul-int/2addr v0, v1

    .line 26
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 28
    const/4 v3, 0x0

    .line 29
    if-nez v2, :cond_0

    .line 31
    move v2, v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 36
    move-result v2

    .line 37
    :goto_0
    add-int/2addr v0, v2

    .line 38
    mul-int/2addr v0, v1

    .line 39
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 41
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 44
    move-result v0

    .line 45
    iget-boolean v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 47
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 50
    move-result v0

    .line 51
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 53
    invoke-virtual {v2}, Landroidx/compose/foundation/text/m5;->hashCode()I

    .line 56
    move-result v2

    .line 57
    add-int/2addr v2, v0

    .line 58
    mul-int/2addr v2, v1

    .line 59
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 61
    if-nez v0, :cond_1

    .line 63
    move v0, v3

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 68
    move-result v0

    .line 69
    :goto_1
    add-int/2addr v2, v0

    .line 70
    mul-int/2addr v2, v1

    .line 71
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 73
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 76
    move-result v0

    .line 77
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 79
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 82
    move-result v2

    .line 83
    add-int/2addr v2, v0

    .line 84
    mul-int/2addr v2, v1

    .line 85
    iget-boolean v0, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 87
    invoke-static {v0, v2, v1}, Landroidx/compose/animation/y2;->a(ZII)I

    .line 90
    move-result v0

    .line 91
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 93
    if-nez v1, :cond_2

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 99
    move-result v3

    .line 100
    :goto_2
    add-int/2addr v0, v3

    .line 101
    return v0
.end method

.method public final s(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)Landroidx/compose/foundation/text/input/internal/g5;
    .locals 13
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/text/m5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/text/input/f;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlinx/coroutines/flow/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Landroidx/compose/foundation/text/input/c;",
            "ZZ",
            "Landroidx/compose/foundation/text/m5;",
            "Landroidx/compose/foundation/text/input/f;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Z",
            "Lkotlinx/coroutines/flow/h0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/foundation/text/input/internal/g5;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/g5;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object/from16 v3, p3

    .line 7
    move-object/from16 v4, p4

    .line 9
    move/from16 v5, p5

    .line 11
    move/from16 v6, p6

    .line 13
    move-object/from16 v7, p7

    .line 15
    move-object/from16 v8, p8

    .line 17
    move/from16 v9, p9

    .line 19
    move-object/from16 v10, p10

    .line 21
    move/from16 v11, p11

    .line 23
    move-object/from16 v12, p12

    .line 25
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/input/internal/g5;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V

    .line 28
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "TextFieldDecoratorModifier(textFieldState="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", textLayoutState="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", textFieldSelectionState="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", filter="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, ", enabled="

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 53
    const-string v1, ", readOnly="

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 63
    const-string v1, ", keyboardOptions="

    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    const-string v1, ", keyboardActionHandler="

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v1, ", singleLine="

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 93
    const-string v1, ", interactionSource="

    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 103
    const-string v1, ", isPassword="

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    iget-boolean v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 113
    const-string v1, ", stylusHandwritingTrigger="

    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 123
    const/16 v1, 0x29

    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    return-object v0
.end method

.method public u()Landroidx/compose/foundation/text/input/internal/j6;
    .locals 13
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/j6;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 13
    iget-boolean v6, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 17
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 19
    iget-boolean v9, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 21
    iget-object v10, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 23
    iget-boolean v11, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 25
    iget-object v12, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 27
    invoke-direct/range {v0 .. v12}, Landroidx/compose/foundation/text/input/internal/j6;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V

    .line 30
    return-object v0
.end method

.method public v(Landroidx/compose/foundation/text/input/internal/j6;)V
    .locals 13
    .param p1    # Landroidx/compose/foundation/text/input/internal/j6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/g5;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/g5;->d:Landroidx/compose/foundation/text/input/internal/d7;

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/g5;->e:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/input/internal/g5;->f:Landroidx/compose/foundation/text/input/c;

    .line 9
    iget-boolean v5, p0, Landroidx/compose/foundation/text/input/internal/g5;->g:Z

    .line 11
    iget-boolean v6, p0, Landroidx/compose/foundation/text/input/internal/g5;->h:Z

    .line 13
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/g5;->i:Landroidx/compose/foundation/text/m5;

    .line 15
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/g5;->j:Landroidx/compose/foundation/text/input/f;

    .line 17
    iget-boolean v9, p0, Landroidx/compose/foundation/text/input/internal/g5;->k:Z

    .line 19
    iget-object v10, p0, Landroidx/compose/foundation/text/input/internal/g5;->l:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget-boolean v11, p0, Landroidx/compose/foundation/text/input/internal/g5;->m:Z

    .line 23
    iget-object v12, p0, Landroidx/compose/foundation/text/input/internal/g5;->n:Lkotlinx/coroutines/flow/h0;

    .line 25
    move-object v0, p1

    .line 26
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/foundation/text/input/internal/j6;->ke(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/c;ZZLandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/input/f;ZLandroidx/compose/foundation/interaction/j;ZLkotlinx/coroutines/flow/h0;)V

    .line 29
    return-void
.end method
