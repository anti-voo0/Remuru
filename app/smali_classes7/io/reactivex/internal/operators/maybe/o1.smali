.class public final enum Lio/reactivex/internal/operators/maybe/o1;
.super Ljava/lang/Enum;
.source "MaybeToPublisher.java"

# interfaces
.implements Lqb/o;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/reactivex/internal/operators/maybe/o1;",
        ">;",
        "Lqb/o<",
        "Lio/reactivex/y<",
        "Ljava/lang/Object;",
        ">;",
        "Lorg/reactivestreams/u<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/reactivex/internal/operators/maybe/o1;

.field public static final enum INSTANCE:Lio/reactivex/internal/operators/maybe/o1;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/o1;

    .line 3
    const-string v1, "INSTANCE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 11
    filled-new-array {v0}, [Lio/reactivex/internal/operators/maybe/o1;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lio/reactivex/internal/operators/maybe/o1;->$VALUES:[Lio/reactivex/internal/operators/maybe/o1;

    .line 17
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method public static b()Lqb/o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lqb/o<",
            "Lio/reactivex/y<",
            "TT;>;",
            "Lorg/reactivestreams/u<",
            "TT;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->INSTANCE:Lio/reactivex/internal/operators/maybe/o1;

    .line 3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lio/reactivex/internal/operators/maybe/o1;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lio/reactivex/internal/operators/maybe/o1;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/reactivex/internal/operators/maybe/o1;

    .line 9
    return-object p0
.end method

.method public static values()[Lio/reactivex/internal/operators/maybe/o1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/maybe/o1;->$VALUES:[Lio/reactivex/internal/operators/maybe/o1;

    .line 3
    invoke-virtual {v0}, [Lio/reactivex/internal/operators/maybe/o1;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/maybe/o1;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lio/reactivex/y;)Lorg/reactivestreams/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/y<",
            "Ljava/lang/Object;",
            ">;)",
            "Lorg/reactivestreams/u<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 3
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 6
    return-object v0
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lio/reactivex/y;

    .line 3
    new-instance v0, Lio/reactivex/internal/operators/maybe/m1;

    .line 5
    invoke-direct {v0, p1}, Lio/reactivex/internal/operators/maybe/m1;-><init>(Lio/reactivex/y;)V

    .line 8
    return-object v0
.end method
