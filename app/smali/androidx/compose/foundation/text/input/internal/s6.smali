.class public abstract Landroidx/compose/foundation/text/input/internal/s6;
.super Ljava/lang/Object;
.source "TextFieldKeyEventHandler.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/input/internal/s6$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldKeyEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,310:1\n1#2:311\n61#3:312\n70#4:313\n23#5:314\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n*L\n305#1:312\n305#1:313\n305#1:314\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008!\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JU\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J7\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ]\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u0011H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008!\u0010\"R\u0014\u0010\'\u001a\u00020$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010,\u00a8\u0006."
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/s6;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/input/key/c;",
        "event",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/q;",
        "clipboardKeyCommandsHandler",
        "Landroidx/compose/ui/platform/v4;",
        "keyboardController",
        "",
        "editable",
        "singleLine",
        "Lkotlin/Function0;",
        "onSubmit",
        "f",
        "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z",
        "",
        "c",
        "(Landroidx/compose/foundation/text/input/internal/d7;)F",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/ui/focus/s;",
        "focusManager",
        "e",
        "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/focus/s;Landroidx/compose/ui/platform/v4;)Z",
        "d",
        "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z",
        "Landroidx/compose/foundation/text/input/internal/selection/n;",
        "a",
        "Landroidx/compose/foundation/text/input/internal/selection/n;",
        "preparedSelectionState",
        "Landroidx/compose/foundation/text/j4;",
        "b",
        "Landroidx/compose/foundation/text/j4;",
        "deadKeyCombiner",
        "Landroidx/compose/foundation/text/d5;",
        "Landroidx/compose/foundation/text/d5;",
        "keyMapping",
        "Landroidx/collection/i2;",
        "Landroidx/collection/i2;",
        "currentlyConsumedDownKeys",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldKeyEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,310:1\n1#2:311\n61#3:312\n70#4:313\n23#5:314\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n*L\n305#1:312\n305#1:313\n305#1:314\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/internal/selection/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/text/j4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/foundation/text/d5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/collection/i2;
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 6
    invoke-direct {v0}, Landroidx/compose/foundation/text/input/internal/selection/n;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/s6;->a:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 11
    new-instance v0, Landroidx/compose/foundation/text/j4;

    .line 13
    invoke-direct {v0}, Landroidx/compose/foundation/text/j4;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/s6;->b:Landroidx/compose/foundation/text/j4;

    .line 18
    invoke-static {}, Landroidx/compose/foundation/text/f5;->a()Landroidx/compose/foundation/text/d5;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/foundation/text/input/internal/s6;->c:Landroidx/compose/foundation/text/d5;

    .line 24
    return-void
.end method

.method public static a(Landroidx/compose/foundation/text/input/internal/selection/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->M()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static b(Landroidx/compose/foundation/text/input/internal/selection/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->D()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final c(Landroidx/compose/foundation/text/input/internal/d7;)F
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d7;->k()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-object v0, v2

    .line 16
    :goto_0
    if-eqz v0, :cond_3

    .line 18
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/d7;->e()Landroidx/compose/ui/layout/j0;

    .line 21
    move-result-object p1

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object p1, v2

    .line 32
    :goto_1
    if-eqz p1, :cond_2

    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v3, 0x2

    .line 36
    invoke-static {p1, v0, v1, v3, v2}, Landroidx/compose/ui/layout/j0;->T(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;ZILjava/lang/Object;)Lo0/j;

    .line 39
    move-result-object v2

    .line 40
    :cond_2
    if-eqz v2, :cond_3

    .line 42
    invoke-virtual {v2}, Lo0/j;->z()J

    .line 45
    move-result-wide v0

    .line 46
    const-wide v2, 0xffffffffL

    .line 51
    and-long/2addr v0, v2

    .line 52
    long-to-int p1, v0

    .line 53
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 56
    move-result p1

    .line 57
    return p1

    .line 58
    :cond_3
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 60
    return p1
.end method

.method private final f(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/b5;",
            "+",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/platform/v4;",
            "ZZ",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/q7;->a(Landroid/view/KeyEvent;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/s6;->b:Landroidx/compose/foundation/text/j4;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/j4;->a(Landroid/view/KeyEvent;)Ljava/lang/Integer;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    new-instance p3, Ljava/lang/StringBuilder;

    .line 19
    const/4 p4, 0x2

    .line 20
    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 26
    move-result p4

    .line 27
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->appendCodePoint(I)Ljava/lang/StringBuilder;

    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v4

    .line 35
    if-eqz p6, :cond_8

    .line 37
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/t6;->b(Landroid/view/KeyEvent;)Z

    .line 40
    move-result p1

    .line 41
    xor-int/lit8 v7, p1, 0x1

    .line 43
    const/4 v5, 0x1

    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v8, 0x4

    .line 46
    const/4 v9, 0x0

    .line 47
    move-object v3, p2

    .line 48
    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 51
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/s6;->a:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 53
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/internal/selection/n;->b()V

    .line 56
    return v2

    .line 57
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/s6;->c:Landroidx/compose/foundation/text/d5;

    .line 59
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/d5;->a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;

    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_8

    .line 65
    invoke-virtual {v0}, Landroidx/compose/foundation/text/b5;->b()Z

    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_1

    .line 71
    if-nez p6, :cond_1

    .line 73
    goto/16 :goto_3

    .line 75
    :cond_1
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/d7;->f()Landroidx/compose/ui/text/m4;

    .line 78
    move-result-object v5

    .line 79
    invoke-direct {p0, p3}, Landroidx/compose/foundation/text/input/internal/s6;->c(Landroidx/compose/foundation/text/input/internal/d7;)F

    .line 82
    move-result v7

    .line 83
    new-instance v3, Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 85
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/t6;->b(Landroid/view/KeyEvent;)Z

    .line 88
    move-result v6

    .line 89
    iget-object v8, p0, Landroidx/compose/foundation/text/input/internal/s6;->a:Landroidx/compose/foundation/text/input/internal/selection/n;

    .line 91
    move-object v4, p2

    .line 92
    invoke-direct/range {v3 .. v8}, Landroidx/compose/foundation/text/input/internal/selection/e;-><init>(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/m4;ZFLandroidx/compose/foundation/text/input/internal/selection/n;)V

    .line 95
    move-object p3, v3

    .line 96
    sget-object v3, Landroidx/compose/foundation/text/input/internal/s6$a;->a:[I

    .line 98
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 101
    move-result v4

    .line 102
    aget v3, v3, v4

    .line 104
    packed-switch v3, :pswitch_data_0

    .line 107
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 109
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 112
    throw p1

    .line 113
    :pswitch_0
    invoke-interface {p5}, Landroidx/compose/ui/platform/v4;->a()V

    .line 116
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    goto/16 :goto_1

    .line 120
    :pswitch_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    goto/16 :goto_1

    .line 124
    :pswitch_2
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/n7;->H()V

    .line 127
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    goto/16 :goto_1

    .line 131
    :pswitch_3
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/n7;->R()V

    .line 134
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    goto/16 :goto_1

    .line 138
    :pswitch_4
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->j()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 141
    goto/16 :goto_1

    .line 143
    :pswitch_5
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Q()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 146
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 149
    goto/16 :goto_1

    .line 151
    :pswitch_6
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->R()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 154
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 157
    goto/16 :goto_1

    .line 159
    :pswitch_7
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->C()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 162
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 165
    goto/16 :goto_1

    .line 167
    :pswitch_8
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->X()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 170
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 173
    goto/16 :goto_1

    .line 175
    :pswitch_9
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->B()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 178
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 181
    goto/16 :goto_1

    .line 183
    :pswitch_a
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->W()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 186
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 189
    goto/16 :goto_1

    .line 191
    :pswitch_b
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->U()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 194
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 197
    goto/16 :goto_1

    .line 199
    :pswitch_c
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->T()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 202
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 205
    goto/16 :goto_1

    .line 207
    :pswitch_d
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->S()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 210
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 213
    goto/16 :goto_1

    .line 215
    :pswitch_e
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->V()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 218
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 221
    goto/16 :goto_1

    .line 223
    :pswitch_f
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->G()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 226
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 229
    goto/16 :goto_1

    .line 231
    :pswitch_10
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->K()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 234
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 237
    goto/16 :goto_1

    .line 239
    :pswitch_11
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->N()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 242
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 245
    goto/16 :goto_1

    .line 247
    :pswitch_12
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->E()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 250
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 253
    goto/16 :goto_1

    .line 255
    :pswitch_13
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->M()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 258
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 261
    goto/16 :goto_1

    .line 263
    :pswitch_14
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->D()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 266
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Z()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 269
    goto/16 :goto_1

    .line 271
    :pswitch_15
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Y()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 274
    goto/16 :goto_1

    .line 276
    :pswitch_16
    if-nez p7, :cond_2

    .line 278
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/t6;->b(Landroid/view/KeyEvent;)Z

    .line 281
    move-result p1

    .line 282
    xor-int/lit8 v7, p1, 0x1

    .line 284
    const/4 v5, 0x1

    .line 285
    const/4 v6, 0x0

    .line 286
    const-string v4, "\t"

    .line 288
    const/4 v8, 0x4

    .line 289
    const/4 v9, 0x0

    .line 290
    move-object v3, p2

    .line 291
    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 294
    move v1, v2

    .line 295
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    goto/16 :goto_2

    .line 299
    :pswitch_17
    if-nez p7, :cond_3

    .line 301
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/t6;->b(Landroid/view/KeyEvent;)Z

    .line 304
    move-result p1

    .line 305
    xor-int/lit8 v7, p1, 0x1

    .line 307
    const/4 v5, 0x1

    .line 308
    const/4 v6, 0x0

    .line 309
    const-string v4, "\n"

    .line 311
    const/4 v8, 0x4

    .line 312
    const/4 v9, 0x0

    .line 313
    move-object v3, p2

    .line 314
    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/text/input/internal/n7;->K(Landroidx/compose/foundation/text/input/internal/n7;Ljava/lang/CharSequence;ZLandroidx/compose/foundation/text/input/internal/undo/c;ZILjava/lang/Object;)V

    .line 317
    move v1, v2

    .line 318
    goto :goto_0

    .line 319
    :cond_3
    invoke-interface/range {p8 .. p8}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 322
    move-result-object p1

    .line 323
    check-cast p1, Ljava/lang/Boolean;

    .line 325
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 328
    move-result p1

    .line 329
    move v1, p1

    .line 330
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 332
    goto/16 :goto_2

    .line 334
    :pswitch_18
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->S()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 337
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 340
    goto/16 :goto_1

    .line 342
    :pswitch_19
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->V()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 345
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 348
    goto/16 :goto_1

    .line 350
    :pswitch_1a
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->H()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 353
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 356
    goto/16 :goto_1

    .line 358
    :pswitch_1b
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->L()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 361
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 364
    goto/16 :goto_1

    .line 366
    :pswitch_1c
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->F()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 369
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 372
    goto :goto_1

    .line 373
    :pswitch_1d
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->J()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 376
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->i()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 379
    goto :goto_1

    .line 380
    :pswitch_1e
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->Q()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 383
    goto :goto_1

    .line 384
    :pswitch_1f
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->R()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 387
    goto :goto_1

    .line 388
    :pswitch_20
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->U()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 391
    goto :goto_1

    .line 392
    :pswitch_21
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->T()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 395
    goto :goto_1

    .line 396
    :pswitch_22
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->S()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 399
    goto :goto_1

    .line 400
    :pswitch_23
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->V()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 403
    goto :goto_1

    .line 404
    :pswitch_24
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->C()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 407
    goto :goto_1

    .line 408
    :pswitch_25
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->X()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 411
    goto :goto_1

    .line 412
    :pswitch_26
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->B()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 415
    goto :goto_1

    .line 416
    :pswitch_27
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->W()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 419
    goto :goto_1

    .line 420
    :pswitch_28
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->G()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 423
    goto :goto_1

    .line 424
    :pswitch_29
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->K()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 427
    goto :goto_1

    .line 428
    :pswitch_2a
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->N()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 431
    goto :goto_1

    .line 432
    :pswitch_2b
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->E()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 435
    goto :goto_1

    .line 436
    :pswitch_2c
    new-instance p1, Landroidx/compose/foundation/text/input/internal/r6;

    .line 438
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 441
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/text/input/internal/selection/e;->h(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 444
    goto :goto_1

    .line 445
    :pswitch_2d
    new-instance p1, Landroidx/compose/foundation/text/input/internal/q6;

    .line 447
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 450
    invoke-virtual {p3, p1}, Landroidx/compose/foundation/text/input/internal/selection/e;->g(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 453
    goto :goto_1

    .line 454
    :pswitch_2e
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 457
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 459
    :goto_1
    move v1, v2

    .line 460
    :goto_2
    sget-object p1, Landroidx/compose/foundation/text/b5;->UP:Landroidx/compose/foundation/text/b5;

    .line 462
    if-eq v0, p1, :cond_4

    .line 464
    sget-object p1, Landroidx/compose/foundation/text/b5;->DOWN:Landroidx/compose/foundation/text/b5;

    .line 466
    if-eq v0, p1, :cond_4

    .line 468
    sget-object p1, Landroidx/compose/foundation/text/b5;->LEFT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 470
    if-eq v0, p1, :cond_4

    .line 472
    sget-object p1, Landroidx/compose/foundation/text/b5;->RIGHT_CHAR:Landroidx/compose/foundation/text/b5;

    .line 474
    if-ne v0, p1, :cond_5

    .line 476
    :cond_4
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->k()Landroidx/compose/foundation/text/input/m;

    .line 479
    move-result-object p1

    .line 480
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 483
    move-result-wide v0

    .line 484
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->w()J

    .line 487
    move-result-wide v4

    .line 488
    invoke-static {v0, v1, v4, v5}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 491
    move-result p1

    .line 492
    xor-int/lit8 v1, p1, 0x1

    .line 494
    :cond_5
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->w()J

    .line 497
    move-result-wide v4

    .line 498
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->k()Landroidx/compose/foundation/text/input/m;

    .line 501
    move-result-object p1

    .line 502
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 505
    move-result-wide v6

    .line 506
    invoke-static {v4, v5, v6, v7}, Landroidx/compose/ui/text/t4;->g(JJ)Z

    .line 509
    move-result p1

    .line 510
    if-nez p1, :cond_6

    .line 512
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->w()J

    .line 515
    move-result-wide v4

    .line 516
    invoke-virtual {p2, v4, v5}, Landroidx/compose/foundation/text/input/internal/n7;->O(J)V

    .line 519
    :cond_6
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->x()Landroidx/compose/foundation/text/input/internal/p7;

    .line 522
    move-result-object p1

    .line 523
    if-eqz p1, :cond_8

    .line 525
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->x()Landroidx/compose/foundation/text/input/internal/p7;

    .line 528
    move-result-object p1

    .line 529
    if-eqz p1, :cond_8

    .line 531
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/n7;->u()Landroidx/compose/foundation/text/input/m;

    .line 534
    move-result-object p4

    .line 535
    invoke-virtual {p4}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 538
    move-result-wide v4

    .line 539
    invoke-static {v4, v5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 542
    move-result p4

    .line 543
    if-eqz p4, :cond_7

    .line 545
    new-instance p3, Landroidx/compose/foundation/text/input/internal/u4;

    .line 547
    invoke-direct {p3, p1, p1}, Landroidx/compose/foundation/text/input/internal/u4;-><init>(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V

    .line 550
    invoke-virtual {p2, p3}, Landroidx/compose/foundation/text/input/internal/n7;->Q(Landroidx/compose/foundation/text/input/internal/u4;)V

    .line 553
    return v1

    .line 554
    :cond_7
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/e;->l()Landroidx/compose/foundation/text/input/internal/u4;

    .line 557
    move-result-object p3

    .line 558
    const/4 p4, 0x0

    .line 559
    invoke-static {p3, p4, p1, v2, p4}, Landroidx/compose/foundation/text/input/internal/u4;->d(Landroidx/compose/foundation/text/input/internal/u4;Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;ILjava/lang/Object;)Landroidx/compose/foundation/text/input/internal/u4;

    .line 562
    move-result-object p1

    .line 563
    invoke-virtual {p2, p1}, Landroidx/compose/foundation/text/input/internal/n7;->Q(Landroidx/compose/foundation/text/input/internal/u4;)V

    .line 566
    :cond_8
    :goto_3
    return v1

    .line 104
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2e
        :pswitch_2e
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static final g(Landroidx/compose/foundation/text/input/internal/selection/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->D()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Landroidx/compose/foundation/text/input/internal/selection/e;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/input/internal/selection/e;->M()Landroidx/compose/foundation/text/input/internal/selection/e;

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public d(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z
    .locals 11
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/platform/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/b5;",
            "+",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/platform/v4;",
            "ZZ",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->a(Landroid/view/KeyEvent;)J

    .line 4
    move-result-wide v9

    .line 5
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 8
    move-result v1

    .line 9
    sget-object v2, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/input/key/d;->b()I

    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    if-ne v1, v3, :cond_2

    .line 21
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/s6;->d:Landroidx/collection/i2;

    .line 23
    if-eqz v1, :cond_1

    .line 25
    invoke-virtual {v1, v9, v10}, Landroidx/collection/g1;->d(J)Z

    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x1

    .line 30
    if-ne v1, v2, :cond_1

    .line 32
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/s6;->d:Landroidx/collection/i2;

    .line 34
    if-eqz v1, :cond_0

    .line 36
    invoke-virtual {v1, v9, v10}, Landroidx/collection/i2;->X(J)Z

    .line 39
    :cond_0
    return v2

    .line 40
    :cond_1
    return v4

    .line 41
    :cond_2
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 44
    move-result v1

    .line 45
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    invoke-static {}, Landroidx/compose/ui/input/key/d;->c()I

    .line 51
    move-result v2

    .line 52
    if-ne v1, v2, :cond_3

    .line 54
    invoke-static {p1}, Landroidx/compose/foundation/text/q7;->a(Landroid/view/KeyEvent;)Z

    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_3

    .line 60
    return v4

    .line 61
    :cond_3
    move-object v0, p0

    .line 62
    move-object v1, p1

    .line 63
    move-object v2, p2

    .line 64
    move-object v3, p3

    .line 65
    move-object/from16 v4, p5

    .line 67
    move-object/from16 v5, p6

    .line 69
    move/from16 v6, p7

    .line 71
    move/from16 v7, p8

    .line 73
    move-object/from16 v8, p9

    .line 75
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/input/internal/s6;->f(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z

    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_5

    .line 81
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/s6;->d:Landroidx/collection/i2;

    .line 83
    if-nez v2, :cond_4

    .line 85
    new-instance v2, Landroidx/collection/i2;

    .line 87
    const/4 v3, 0x3

    .line 88
    invoke-direct {v2, v3}, Landroidx/collection/i2;-><init>(I)V

    .line 91
    iput-object v2, p0, Landroidx/compose/foundation/text/input/internal/s6;->d:Landroidx/collection/i2;

    .line 93
    :cond_4
    invoke-virtual {v2, v9, v10}, Landroidx/collection/i2;->U(J)V

    .line 96
    :cond_5
    return v1
.end method

.method public e(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/ui/focus/s;Landroidx/compose/ui/platform/v4;)Z
    .locals 0
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/focus/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/platform/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 8
    move-result-wide p4

    .line 9
    invoke-static {p4, p5}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_0

    .line 15
    invoke-static {p1}, Landroidx/compose/foundation/text/c5;->a(Landroid/view/KeyEvent;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p3}, Landroidx/compose/foundation/text/input/internal/selection/a0;->Q()V

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    return p1
.end method
