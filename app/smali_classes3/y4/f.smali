.class public final synthetic Ly4/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/annimon/stream/function/h;


# instance fields
.field public final synthetic a:Ly4/i;


# direct methods
.method public synthetic constructor <init>(Ly4/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ly4/f;->a:Ly4/i;

    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ly4/f;->a:Ly4/i;

    .line 3
    check-cast p1, Lcom/applandeo/materialcalendarview/m;

    .line 5
    invoke-static {v0, p1}, Ly4/i;->h(Ly4/i;Lcom/applandeo/materialcalendarview/m;)V

    .line 8
    return-void
.end method
