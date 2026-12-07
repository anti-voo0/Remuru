.class public final synthetic Lz4/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/annimon/stream/function/z0;


# instance fields
.field public final synthetic a:Ljava/util/Calendar;


# direct methods
.method public synthetic constructor <init>(Ljava/util/Calendar;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lz4/g;->a:Ljava/util/Calendar;

    .line 6
    return-void
.end method


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lz4/g;->a:Ljava/util/Calendar;

    .line 3
    check-cast p1, Ljava/util/Calendar;

    .line 5
    invoke-static {p1, v0}, Lz4/i;->j(Ljava/util/Calendar;Ljava/util/Calendar;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
