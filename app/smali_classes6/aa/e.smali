.class public final Laa/e;
.super Ljava/lang/Object;
.source "KidAskUseAppWithPinCodeAlertDbEntity.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Laa/d;",
        "Lcom/sand/airdroidkids/viewmodel/h$a$b;",
        "b",
        "(Laa/d;)Lcom/sand/airdroidkids/viewmodel/h$a$b;",
        "a",
        "(Lcom/sand/airdroidkids/viewmodel/h$a$b;)Laa/d;",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Lcom/sand/airdroidkids/viewmodel/h$a$b;)Laa/d;
    .locals 9
    .param p0    # Lcom/sand/airdroidkids/viewmodel/h$a$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lcom/sand/airdroidkids/viewmodel/h$a$b;->i()Lcom/sand/airdroidkids/viewmodel/h$c;

    .line 9
    move-result-object v0

    .line 10
    instance-of v1, v0, Lcom/sand/airdroidkids/viewmodel/h$c$a;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    check-cast v0, Lcom/sand/airdroidkids/viewmodel/h$c$a;

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 20
    new-instance v1, Laa/d;

    .line 22
    invoke-virtual {v0}, Lcom/sand/airdroidkids/viewmodel/h$c$a;->d()Ljava/lang/String;

    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {p0}, Lcom/sand/airdroidkids/viewmodel/h$a$b;->h()Lcom/sand/airdroidkids/viewmodel/x0$e;

    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {p0}, Lcom/sand/airdroidkids/viewmodel/h$a$b;->j()J

    .line 33
    move-result-wide v5

    .line 34
    const/4 v7, 0x1

    .line 35
    const/4 v8, 0x0

    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-direct/range {v1 .. v8}, Laa/d;-><init>(ILjava/lang/String;Lcom/sand/airdroidkids/viewmodel/x0$e;JILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 40
    return-object v1

    .line 41
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 43
    const-string v0, "Only app targets can be stored as app PIN alerts"

    .line 45
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    throw p0
.end method

.method public static final b(Laa/d;)Lcom/sand/airdroidkids/viewmodel/h$a$b;
    .locals 7
    .param p0    # Laa/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v1, Lcom/sand/airdroidkids/viewmodel/h$a$b;

    .line 8
    invoke-virtual {p0}, Laa/d;->j()Lcom/sand/airdroidkids/viewmodel/x0$e;

    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {p0}, Laa/d;->g()J

    .line 15
    move-result-wide v4

    .line 16
    new-instance v6, Lcom/sand/airdroidkids/viewmodel/h$c$a;

    .line 18
    invoke-virtual {p0}, Laa/d;->i()Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v6, p0}, Lcom/sand/airdroidkids/viewmodel/h$c$a;-><init>(Ljava/lang/String;)V

    .line 25
    const-string v2, ""

    .line 27
    invoke-direct/range {v1 .. v6}, Lcom/sand/airdroidkids/viewmodel/h$a$b;-><init>(Ljava/lang/String;Lcom/sand/airdroidkids/viewmodel/x0$e;JLcom/sand/airdroidkids/viewmodel/h$c;)V

    .line 30
    return-object v1
.end method
