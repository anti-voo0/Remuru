.class public final synthetic Lcom/applandeo/materialcalendarview/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/annimon/stream/function/q;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lz4/p;

    .line 3
    invoke-virtual {p1}, Lz4/p;->a()Ljava/util/Calendar;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
