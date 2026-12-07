.class public final Landroidx/compose/foundation/text/f5$a;
.super Ljava/lang/Object;
.source "KeyMapping.android.kt"

# interfaces
.implements Landroidx/compose/foundation/text/d5;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/foundation/text/f5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "androidx/compose/foundation/text/f5$a",
        "Landroidx/compose/foundation/text/d5;",
        "Landroidx/compose/ui/input/key/c;",
        "event",
        "Landroidx/compose/foundation/text/b5;",
        "a",
        "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;",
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


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;
    .locals 5

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/foundation/text/h5;->a(Landroid/view/KeyEvent;)I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/foundation/text/g5;->b:Landroidx/compose/foundation/text/g5$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/foundation/text/g5;->c()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    if-ne v0, v1, :cond_3

    .line 17
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 24
    move-result-wide v0

    .line 25
    sget-object v3, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 27
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 33
    move-result-wide v3

    .line 34
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 40
    sget-object v2, Landroidx/compose/foundation/text/b5;->SELECT_LINE_LEFT:Landroidx/compose/foundation/text/b5;

    .line 42
    goto/16 :goto_0

    .line 44
    :cond_0
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 47
    move-result-wide v3

    .line 48
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_1

    .line 54
    sget-object v2, Landroidx/compose/foundation/text/b5;->SELECT_LINE_RIGHT:Landroidx/compose/foundation/text/b5;

    .line 56
    goto/16 :goto_0

    .line 58
    :cond_1
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 61
    move-result-wide v3

    .line 62
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 65
    move-result v3

    .line 66
    if-eqz v3, :cond_2

    .line 68
    sget-object v2, Landroidx/compose/foundation/text/b5;->SELECT_HOME:Landroidx/compose/foundation/text/b5;

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 74
    move-result-wide v3

    .line 75
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_8

    .line 81
    sget-object v2, Landroidx/compose/foundation/text/b5;->SELECT_END:Landroidx/compose/foundation/text/b5;

    .line 83
    goto :goto_0

    .line 84
    :cond_3
    invoke-static {}, Landroidx/compose/foundation/text/g5;->a()I

    .line 87
    move-result v1

    .line 88
    if-ne v0, v1, :cond_8

    .line 90
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 93
    move-result v0

    .line 94
    invoke-static {v0}, Landroidx/compose/ui/input/key/j;->a(I)J

    .line 97
    move-result-wide v0

    .line 98
    sget-object v3, Landroidx/compose/ui/input/key/b;->b:Landroidx/compose/ui/input/key/b$a;

    .line 100
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Landroidx/compose/ui/input/key/b;->u0()J

    .line 106
    move-result-wide v3

    .line 107
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_4

    .line 113
    sget-object v2, Landroidx/compose/foundation/text/b5;->LINE_LEFT:Landroidx/compose/foundation/text/b5;

    .line 115
    goto :goto_0

    .line 116
    :cond_4
    invoke-static {}, Landroidx/compose/ui/input/key/b;->v0()J

    .line 119
    move-result-wide v3

    .line 120
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_5

    .line 126
    sget-object v2, Landroidx/compose/foundation/text/b5;->LINE_RIGHT:Landroidx/compose/foundation/text/b5;

    .line 128
    goto :goto_0

    .line 129
    :cond_5
    invoke-static {}, Landroidx/compose/ui/input/key/b;->w0()J

    .line 132
    move-result-wide v3

    .line 133
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 136
    move-result v3

    .line 137
    if-eqz v3, :cond_6

    .line 139
    sget-object v2, Landroidx/compose/foundation/text/b5;->HOME:Landroidx/compose/foundation/text/b5;

    .line 141
    goto :goto_0

    .line 142
    :cond_6
    invoke-static {}, Landroidx/compose/ui/input/key/b;->r0()J

    .line 145
    move-result-wide v3

    .line 146
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 149
    move-result v3

    .line 150
    if-eqz v3, :cond_7

    .line 152
    sget-object v2, Landroidx/compose/foundation/text/b5;->END:Landroidx/compose/foundation/text/b5;

    .line 154
    goto :goto_0

    .line 155
    :cond_7
    invoke-static {}, Landroidx/compose/ui/input/key/b;->n()J

    .line 158
    move-result-wide v3

    .line 159
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/input/key/b;->P4(JJ)Z

    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_8

    .line 165
    sget-object v2, Landroidx/compose/foundation/text/b5;->DELETE_FROM_LINE_START:Landroidx/compose/foundation/text/b5;

    .line 167
    :cond_8
    :goto_0
    if-nez v2, :cond_9

    .line 169
    invoke-static {}, Landroidx/compose/foundation/text/e5;->b()Landroidx/compose/foundation/text/d5;

    .line 172
    move-result-object v0

    .line 173
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/d5;->a(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;

    .line 176
    move-result-object p1

    .line 177
    return-object p1

    .line 178
    :cond_9
    return-object v2
.end method
