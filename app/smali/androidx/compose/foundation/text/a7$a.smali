.class final Landroidx/compose/foundation/text/a7$a;
.super Ljava/lang/Object;
.source "TextFieldFocusModifier.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/a7;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/s;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/input/key/c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/focus/s;

.field final synthetic b:Landroidx/compose/foundation/text/s5;


# direct methods
.method constructor <init>(Landroidx/compose/ui/focus/s;Landroidx/compose/foundation/text/s5;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/a7$a;->a:Landroidx/compose/ui/focus/s;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/a7$a;->b:Landroidx/compose/foundation/text/s5;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/InputEvent;->getDevice()Landroid/view/InputDevice;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto/16 :goto_0

    .line 10
    :cond_0
    const/16 v2, 0x201

    .line 12
    invoke-virtual {v0, v2}, Landroid/view/InputDevice;->supportsSource(I)Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_1

    .line 18
    goto/16 :goto_0

    .line 20
    :cond_1
    invoke-virtual {v0}, Landroid/view/InputDevice;->isVirtual()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    .line 29
    move-result v0

    .line 30
    const v2, 0x2000001

    .line 33
    if-eq v0, v2, :cond_2

    .line 35
    goto/16 :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 40
    move-result v0

    .line 41
    sget-object v2, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 49
    move-result v2

    .line 50
    if-ne v0, v2, :cond_9

    .line 52
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getSource()I

    .line 55
    move-result v0

    .line 56
    const/16 v2, 0x101

    .line 58
    if-ne v0, v2, :cond_3

    .line 60
    goto/16 :goto_0

    .line 62
    :cond_3
    const/16 v0, 0x13

    .line 64
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/a7;->a(Landroid/view/KeyEvent;I)Z

    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_4

    .line 70
    iget-object p1, p0, Landroidx/compose/foundation/text/a7$a;->a:Landroidx/compose/ui/focus/s;

    .line 72
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    invoke-static {}, Landroidx/compose/ui/focus/h;->h()I

    .line 80
    move-result v0

    .line 81
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 84
    move-result v1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    const/16 v0, 0x14

    .line 88
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/a7;->a(Landroid/view/KeyEvent;I)Z

    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_5

    .line 94
    iget-object p1, p0, Landroidx/compose/foundation/text/a7$a;->a:Landroidx/compose/ui/focus/s;

    .line 96
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 98
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    invoke-static {}, Landroidx/compose/ui/focus/h;->a()I

    .line 104
    move-result v0

    .line 105
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 108
    move-result v1

    .line 109
    goto :goto_0

    .line 110
    :cond_5
    const/16 v0, 0x15

    .line 112
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/a7;->a(Landroid/view/KeyEvent;I)Z

    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_6

    .line 118
    iget-object p1, p0, Landroidx/compose/foundation/text/a7$a;->a:Landroidx/compose/ui/focus/s;

    .line 120
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 122
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    invoke-static {}, Landroidx/compose/ui/focus/h;->d()I

    .line 128
    move-result v0

    .line 129
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 132
    move-result v1

    .line 133
    goto :goto_0

    .line 134
    :cond_6
    const/16 v0, 0x16

    .line 136
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/a7;->a(Landroid/view/KeyEvent;I)Z

    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_7

    .line 142
    iget-object p1, p0, Landroidx/compose/foundation/text/a7$a;->a:Landroidx/compose/ui/focus/s;

    .line 144
    sget-object v0, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 146
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    invoke-static {}, Landroidx/compose/ui/focus/h;->g()I

    .line 152
    move-result v0

    .line 153
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/s;->c(I)Z

    .line 156
    move-result v1

    .line 157
    goto :goto_0

    .line 158
    :cond_7
    const/16 v0, 0x17

    .line 160
    invoke-static {p1, v0}, Landroidx/compose/foundation/text/a7;->a(Landroid/view/KeyEvent;I)Z

    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_9

    .line 166
    iget-object p1, p0, Landroidx/compose/foundation/text/a7$a;->b:Landroidx/compose/foundation/text/s5;

    .line 168
    invoke-virtual {p1}, Landroidx/compose/foundation/text/s5;->l()Landroidx/compose/ui/platform/v4;

    .line 171
    move-result-object p1

    .line 172
    if-eqz p1, :cond_8

    .line 174
    invoke-interface {p1}, Landroidx/compose/ui/platform/v4;->a()V

    .line 177
    :cond_8
    const/4 v1, 0x1

    .line 178
    :cond_9
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 181
    move-result-object p1

    .line 182
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/key/c;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/input/key/c;->h()Landroid/view/KeyEvent;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/a7$a;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
