.class public final synthetic Ly4/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/annimon/stream/function/z0;


# instance fields
.field public final synthetic a:Ly4/i;


# direct methods
.method public synthetic constructor <init>(Ly4/i;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ly4/c;->a:Ly4/i;

    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Ly4/c;->a:Ly4/i;

    .line 3
    check-cast p1, Ljava/util/Calendar;

    .line 5
    invoke-static {v0, p1}, Ly4/i;->f(Ly4/i;Ljava/util/Calendar;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
