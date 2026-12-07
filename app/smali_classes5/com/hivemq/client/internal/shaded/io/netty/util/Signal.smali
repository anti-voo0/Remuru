.class public final Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;
.super Ljava/lang/Error;
.source "Signal.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Error;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Constant<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;",
        ">;"
    }
.end annotation


# static fields
.field private static final pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x311aa53385c8549L


# instance fields
.field private final constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    .line 8
    return-void
.end method

.method private constructor <init>(ILjava/lang/String;)V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Error;-><init>()V

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    invoke-direct {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;-><init>(ILjava/lang/String;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    return-void
.end method

.method synthetic constructor <init>(ILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;-><init>(ILjava/lang/String;)V

    return-void
.end method

.method public static valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;"
        }
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->pool:Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ConstantPool;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/Constant;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    return-object p0
.end method


# virtual methods
.method public compareTo(Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;)I
    .locals 1

    .prologue
    if-ne p0, p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;)I

    move-result p1

    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->compareTo(Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;)I

    move-result p1

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public expect(Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;)V
    .locals 3

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    const-string v2, "unexpected signal: "

    .line 10
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method public fillInStackTrace()Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public id()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;->id()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->constant:Lcom/hivemq/client/internal/shaded/io/netty/util/Signal$SignalConstant;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AbstractConstant;->name()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Signal;->name()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
