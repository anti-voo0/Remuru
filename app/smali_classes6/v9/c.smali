.class public final Lv9/c;
.super Ljava/lang/Object;
.source "ExtendedTheme.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExtendedTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,45:1\n75#2:46\n75#2:47\n*S KotlinDebug\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n*L\n40#1:46\n44#1:47\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00088G\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lv9/c;",
        "",
        "<init>",
        "()V",
        "Lv9/a;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Lv9/a;",
        "colors",
        "Lv9/b;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Lv9/b;",
        "feedbackResources",
        "common_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nExtendedTheme.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,45:1\n75#2:46\n75#2:47\n*S KotlinDebug\n*F\n+ 1 ExtendedTheme.kt\ncom/sand/airdroidkid/common/ui/chatui/ui/theme/ExtendedTheme\n*L\n40#1:46\n44#1:47\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lv9/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lv9/c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lv9/c;->a:Lv9/c;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroidx/compose/runtime/h0;I)Lv9/a;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x44a
        key = 0x4c385cbd
        startOffset = 0x413
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getColors"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.ui.theme.ExtendedTheme.<get-colors> (ExtendedTheme.kt:39)"

    .line 10
    const v2, 0x4c385cbd    # 4.832946E7f

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Lv9/f;->e()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lv9/a;

    .line 26
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_1

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 35
    :cond_1
    return-object p1
.end method

.method public final b(Landroidx/compose/runtime/h0;I)Lv9/b;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4cb
        key = -0x2b6fbbd1
        startOffset = 0x489
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getFeedbackResources"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "com.sand.airdroidkid.common.ui.chatui.ui.theme.ExtendedTheme.<get-feedbackResources> (ExtendedTheme.kt:43)"

    .line 10
    const v2, -0x2b6fbbd1

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Lv9/f;->f()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lv9/b;

    .line 26
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_1

    .line 32
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 35
    :cond_1
    return-object p1
.end method
