.class final Landroidx/constraintlayout/compose/y1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "MotionDragHandler.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/y1;->c(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/runtime/b5;Landroidx/constraintlayout/compose/g2;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/g0;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMotionDragHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,195:1\n1225#2,6:196\n1225#2,6:202\n1225#2,6:208\n1225#2,6:214\n*S KotlinDebug\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n*L\n66#1:196,6\n69#1:202,6\n71#1:208,6\n108#1:214,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "d",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMotionDragHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,195:1\n1225#2,6:196\n1225#2,6:202\n1225#2,6:208\n1225#2,6:214\n*S KotlinDebug\n*F\n+ 1 MotionDragHandler.kt\nandroidx/constraintlayout/compose/MotionDragHandlerKt$motionPointerInput$2\n*L\n66#1:196,6\n69#1:202,6\n71#1:208,6\n108#1:214,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/constraintlayout/compose/g2;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/runtime/b5;


# direct methods
.method constructor <init>(Landroidx/constraintlayout/compose/g2;Ljava/lang/Object;Landroidx/compose/runtime/b5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/y1$c;->b:Landroidx/constraintlayout/compose/g2;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/y1$c;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->d:Landroidx/compose/runtime/b5;

    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 5
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x8b6d03a

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, -0x1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    const-string v1, "androidx.constraintlayout.compose.motionPointerInput.<anonymous> (MotionDragHandler.kt:61)"

    .line 16
    invoke-static {v0, p3, v2, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    iget-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->b:Landroidx/constraintlayout/compose/g2;

    .line 21
    invoke-virtual {p3}, Landroidx/constraintlayout/compose/g2;->I()Landroidx/constraintlayout/core/state/t;

    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p3}, Landroidx/constraintlayout/core/state/t;->V()Z

    .line 28
    move-result p3

    .line 29
    if-nez p3, :cond_2

    .line 31
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_1

    .line 37
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 40
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 43
    return-object p1

    .line 44
    :cond_2
    iget-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->c:Ljava/lang/Object;

    .line 46
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result p3

    .line 50
    iget-object v0, p0, Landroidx/constraintlayout/compose/y1$c;->b:Landroidx/constraintlayout/compose/g2;

    .line 52
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$c;->d:Landroidx/compose/runtime/b5;

    .line 54
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 57
    move-result-object v3

    .line 58
    if-nez p3, :cond_3

    .line 60
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 62
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 65
    move-result-object p3

    .line 66
    if-ne v3, p3, :cond_4

    .line 68
    :cond_3
    new-instance v3, Landroidx/constraintlayout/compose/e3;

    .line 70
    invoke-direct {v3, v0, v1}, Landroidx/constraintlayout/compose/e3;-><init>(Landroidx/constraintlayout/compose/g2;Landroidx/compose/runtime/b5;)V

    .line 73
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 76
    :cond_4
    check-cast v3, Landroidx/constraintlayout/compose/e3;

    .line 78
    iget-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->c:Ljava/lang/Object;

    .line 80
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 83
    move-result p3

    .line 84
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 87
    move-result-object v0

    .line 88
    const/4 v1, 0x0

    .line 89
    if-nez p3, :cond_5

    .line 91
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 93
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 96
    move-result-object p3

    .line 97
    if-ne v0, p3, :cond_6

    .line 99
    :cond_5
    const/4 p3, 0x6

    .line 100
    invoke-static {v2, v1, v1, p3, v1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 107
    :cond_6
    check-cast v0, Lkotlinx/coroutines/channels/p;

    .line 109
    iget-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->c:Ljava/lang/Object;

    .line 111
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 114
    move-result v2

    .line 115
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 118
    move-result v4

    .line 119
    or-int/2addr v2, v4

    .line 120
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 123
    move-result-object v4

    .line 124
    if-nez v2, :cond_7

    .line 126
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 128
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 131
    move-result-object v2

    .line 132
    if-ne v4, v2, :cond_8

    .line 134
    :cond_7
    new-instance v4, Landroidx/constraintlayout/compose/y1$c$a;

    .line 136
    invoke-direct {v4, v3, v0, v1}, Landroidx/constraintlayout/compose/y1$c$a;-><init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 139
    invoke-interface {p2, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 142
    :cond_8
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 144
    const/4 v2, 0x0

    .line 145
    invoke-static {p3, v4, p2, v2}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 148
    iget-object p3, p0, Landroidx/constraintlayout/compose/y1$c;->c:Ljava/lang/Object;

    .line 150
    invoke-interface {p2, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 153
    move-result v2

    .line 154
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 157
    move-result v4

    .line 158
    or-int/2addr v2, v4

    .line 159
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 162
    move-result-object v4

    .line 163
    if-nez v2, :cond_9

    .line 165
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 167
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 170
    move-result-object v2

    .line 171
    if-ne v4, v2, :cond_a

    .line 173
    :cond_9
    new-instance v4, Landroidx/constraintlayout/compose/y1$c$b;

    .line 175
    invoke-direct {v4, v3, v0, v1}, Landroidx/constraintlayout/compose/y1$c$b;-><init>(Landroidx/constraintlayout/compose/e3;Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)V

    .line 178
    invoke-interface {p2, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 181
    :cond_a
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 183
    invoke-static {p1, p3, v4}, Landroidx/compose/ui/input/pointer/a1;->h(Landroidx/compose/ui/g0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 186
    move-result-object p1

    .line 187
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 190
    move-result p3

    .line 191
    if-eqz p3, :cond_b

    .line 193
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 196
    :cond_b
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 199
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/constraintlayout/compose/y1$c;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
