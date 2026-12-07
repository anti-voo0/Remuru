.class public interface abstract Lcom/hivemq/client/util/TypeSwitch;
.super Ljava/lang/Object;
.source "TypeSwitch.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/util/TypeSwitch$Never;,
        Lcom/hivemq/client/util/TypeSwitch$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public static never()Lcom/hivemq/client/util/TypeSwitch;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lcom/hivemq/client/util/TypeSwitch<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/util/TypeSwitch$Never;->INSTANCE:Lcom/hivemq/client/util/TypeSwitch$Never;

    .line 3
    return-object v0
.end method

.method public static when(Ljava/lang/Object;)Lcom/hivemq/client/util/TypeSwitch;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lcom/hivemq/client/util/TypeSwitch<",
            "TT;>;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    invoke-static {}, Lcom/hivemq/client/util/TypeSwitch;->never()Lcom/hivemq/client/util/TypeSwitch;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lcom/hivemq/client/util/TypeSwitch$Default;

    .line 10
    invoke-direct {v0, p0}, Lcom/hivemq/client/util/TypeSwitch$Default;-><init>(Ljava/lang/Object;)V

    .line 13
    return-object v0
.end method


# virtual methods
.method public abstract is(Ljava/lang/Class;Ljava/util/function/Consumer;)Lcom/hivemq/client/util/TypeSwitch;
    .param p1    # Ljava/lang/Class;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<I:TT;>(",
            "Ljava/lang/Class<",
            "TI;>;",
            "Ljava/util/function/Consumer<",
            "TI;>;)",
            "Lcom/hivemq/client/util/TypeSwitch<",
            "TT;>;"
        }
    .end annotation
.end method
