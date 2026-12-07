.class final Landroidx/compose/material3/t70$g$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70$g;->n(Landroidx/compose/runtime/h0;I)V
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
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/i80;

.field final synthetic b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/i80;Landroidx/compose/runtime/e5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/i80;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/text/input/y0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$g$a;->a:Landroidx/compose/material3/i80;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$g$a;->b:Landroidx/compose/runtime/e5;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getUnicodeChar()I

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x30

    .line 7
    if-gt v0, p1, :cond_0

    .line 9
    const/16 v0, 0x3a

    .line 11
    if-ge p1, v0, :cond_0

    .line 13
    iget-object p1, p0, Landroidx/compose/material3/t70$g$a;->b:Landroidx/compose/runtime/e5;

    .line 15
    invoke-static {p1}, Landroidx/compose/material3/t70;->j1(Landroidx/compose/runtime/e5;)Landroidx/compose/ui/text/input/y0;

    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->l()J

    .line 22
    move-result-wide v0

    .line 23
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->n(J)I

    .line 26
    move-result p1

    .line 27
    const/4 v0, 0x2

    .line 28
    if-ne p1, v0, :cond_0

    .line 30
    iget-object p1, p0, Landroidx/compose/material3/t70$g$a;->b:Landroidx/compose/runtime/e5;

    .line 32
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/compose/ui/text/input/y0;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 45
    move-result p1

    .line 46
    if-ne p1, v0, :cond_0

    .line 48
    iget-object p1, p0, Landroidx/compose/material3/t70$g$a;->a:Landroidx/compose/material3/i80;

    .line 50
    sget-object v0, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Landroidx/compose/material3/h80;->b()I

    .line 58
    move-result v0

    .line 59
    invoke-interface {p1, v0}, Landroidx/compose/material3/i80;->d(I)V

    .line 62
    :cond_0
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 64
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
    invoke-virtual {p0, p1}, Landroidx/compose/material3/t70$g$a;->d(Landroid/view/KeyEvent;)Ljava/lang/Boolean;

    .line 10
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    return-object p1
.end method
