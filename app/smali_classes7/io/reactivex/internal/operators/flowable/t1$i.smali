.class public final enum Lio/reactivex/internal/operators/flowable/t1$i;
.super Ljava/lang/Enum;
.source "FlowableInternalHelper.java"

# interfaces
.implements Lqb/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "i"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lio/reactivex/internal/operators/flowable/t1$i;",
        ">;",
        "Lqb/g<",
        "Lorg/reactivestreams/w;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lio/reactivex/internal/operators/flowable/t1$i;

.field public static final enum INSTANCE:Lio/reactivex/internal/operators/flowable/t1$i;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/t1$i;

    .line 3
    const-string v1, "INSTANCE"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Lio/reactivex/internal/operators/flowable/t1$i;->INSTANCE:Lio/reactivex/internal/operators/flowable/t1$i;

    .line 11
    filled-new-array {v0}, [Lio/reactivex/internal/operators/flowable/t1$i;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lio/reactivex/internal/operators/flowable/t1$i;->$VALUES:[Lio/reactivex/internal/operators/flowable/t1$i;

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

.method public static valueOf(Ljava/lang/String;)Lio/reactivex/internal/operators/flowable/t1$i;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lio/reactivex/internal/operators/flowable/t1$i;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lio/reactivex/internal/operators/flowable/t1$i;

    .line 9
    return-object p0
.end method

.method public static values()[Lio/reactivex/internal/operators/flowable/t1$i;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/operators/flowable/t1$i;->$VALUES:[Lio/reactivex/internal/operators/flowable/t1$i;

    .line 3
    invoke-virtual {v0}, [Lio/reactivex/internal/operators/flowable/t1$i;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/t1$i;

    .line 9
    return-object v0
.end method


# virtual methods
.method public a(Lorg/reactivestreams/w;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    const-wide v0, 0x7fffffffffffffffL

    .line 6
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 9
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lorg/reactivestreams/w;

    .line 3
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/t1$i;->a(Lorg/reactivestreams/w;)V

    .line 6
    return-void
.end method
