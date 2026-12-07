.class public final synthetic Lz4/c;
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
    check-cast p1, Ljava/util/Calendar;

    .line 3
    invoke-static {p1}, Lz4/f;->b(Ljava/util/Calendar;)Lz4/p;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
