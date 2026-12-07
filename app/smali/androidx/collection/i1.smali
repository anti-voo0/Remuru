.class public Landroidx/collection/i1;
.super Ljava/lang/Object;
.source "LongSparseArray.jvm.kt"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n*L\n1#1,243:1\n218#2:244\n229#2,5:245\n223#2,11:250\n239#2,8:261\n239#2,8:269\n250#2,9:277\n263#2,5:286\n271#2,7:291\n286#2,9:298\n320#2,12:307\n299#2,18:319\n334#2,21:337\n358#2,2:358\n360#2:361\n364#2,5:362\n373#2,2:367\n299#2,18:369\n376#2:387\n380#2:388\n384#2:389\n385#2:393\n388#2,2:395\n299#2,18:397\n391#2:415\n396#2:416\n397#2:420\n400#2,2:422\n299#2,18:424\n404#2:442\n409#2:443\n410#2:447\n413#2,2:449\n299#2,18:451\n416#2,2:469\n421#2,2:471\n299#2,18:473\n424#2:491\n429#2,2:492\n299#2,18:494\n432#2,6:512\n442#2:518\n447#2:519\n452#2,8:520\n463#2,6:528\n299#2,18:534\n470#2,10:552\n483#2,21:562\n1#3:360\n59#4,3:390\n63#4:394\n59#4,3:417\n63#4:421\n59#4,3:444\n63#4:448\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n92#1:244\n92#1:245,5\n99#1:250,11\n103#1:261,8\n106#1:269,8\n115#1:277,9\n118#1:286,5\n127#1:291,7\n138#1:298,9\n144#1:307,12\n144#1:319,18\n144#1:337,21\n150#1:358,2\n150#1:361\n161#1:362,5\n164#1:367,2\n164#1:369,18\n164#1:387\n171#1:388\n183#1:389\n183#1:393\n183#1:395,2\n183#1:397,18\n183#1:415\n195#1:416\n195#1:420\n195#1:422,2\n195#1:424,18\n195#1:442\n203#1:443\n203#1:447\n203#1:449,2\n203#1:451,18\n203#1:469,2\n209#1:471,2\n209#1:473,18\n209#1:491\n218#1:492,2\n218#1:494,18\n218#1:512,6\n221#1:518\n224#1:519\n227#1:520,8\n233#1:528,6\n233#1:534,18\n233#1:552,10\n241#1:562,21\n150#1:360\n183#1:390,3\n183#1:394\n195#1:417,3\n195#1:421\n203#1:444,3\n203#1:448\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001a\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008$\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0016\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0008\u0005\u0008\u0016\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0013\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001a\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\tH\u0096\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001f\u0010\u000e\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0017\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0006J!\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u000fJ\'\u0010\u001d\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u00102\u000e\u0010!\u001a\n\u0012\u0006\u0008\u0001\u0012\u00028\u00000\u0000H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J!\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008$\u0010\u000fJ\u000f\u0010%\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010+\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0017\u00101\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00081\u00102J\u0017\u00103\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00105\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00085\u00106J\u000f\u00107\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u00087\u00108J\u001f\u00109\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u00089\u0010 J\u000f\u0010;\u001a\u00020:H\u0016\u00a2\u0006\u0004\u0008;\u0010<R\u0016\u0010>\u001a\u00020\u00158\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010=R\u0016\u0010A\u001a\u00020?8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00087\u0010@R\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0B8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010DR\u0016\u0010G\u001a\u00020\u00038\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010F\u00a8\u0006H"
    }
    d2 = {
        "Landroidx/collection/i1;",
        "E",
        "",
        "",
        "initialCapacity",
        "<init>",
        "(I)V",
        "c",
        "()Landroidx/collection/i1;",
        "",
        "key",
        "g",
        "(J)Ljava/lang/Object;",
        "defaultValue",
        "h",
        "(JLjava/lang/Object;)Ljava/lang/Object;",
        "",
        "f",
        "(J)V",
        "p",
        "value",
        "",
        "q",
        "(JLjava/lang/Object;)Z",
        "index",
        "r",
        "s",
        "oldValue",
        "newValue",
        "t",
        "(JLjava/lang/Object;Ljava/lang/Object;)Z",
        "m",
        "(JLjava/lang/Object;)V",
        "other",
        "n",
        "(Landroidx/collection/i1;)V",
        "o",
        "v",
        "()I",
        "k",
        "()Z",
        "l",
        "(I)J",
        "w",
        "(I)Ljava/lang/Object;",
        "u",
        "(ILjava/lang/Object;)V",
        "i",
        "(J)I",
        "j",
        "(Ljava/lang/Object;)I",
        "d",
        "(J)Z",
        "e",
        "(Ljava/lang/Object;)Z",
        "b",
        "()V",
        "a",
        "",
        "toString",
        "()Ljava/lang/String;",
        "Z",
        "garbage",
        "",
        "[J",
        "keys",
        "",
        "",
        "[Ljava/lang/Object;",
        "values",
        "I",
        "size",
        "collection"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLongSparseArray.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n+ 2 LongSparseArray.kt\nandroidx/collection/LongSparseArrayKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n*L\n1#1,243:1\n218#2:244\n229#2,5:245\n223#2,11:250\n239#2,8:261\n239#2,8:269\n250#2,9:277\n263#2,5:286\n271#2,7:291\n286#2,9:298\n320#2,12:307\n299#2,18:319\n334#2,21:337\n358#2,2:358\n360#2:361\n364#2,5:362\n373#2,2:367\n299#2,18:369\n376#2:387\n380#2:388\n384#2:389\n385#2:393\n388#2,2:395\n299#2,18:397\n391#2:415\n396#2:416\n397#2:420\n400#2,2:422\n299#2,18:424\n404#2:442\n409#2:443\n410#2:447\n413#2,2:449\n299#2,18:451\n416#2,2:469\n421#2,2:471\n299#2,18:473\n424#2:491\n429#2,2:492\n299#2,18:494\n432#2,6:512\n442#2:518\n447#2:519\n452#2,8:520\n463#2,6:528\n299#2,18:534\n470#2,10:552\n483#2,21:562\n1#3:360\n59#4,3:390\n63#4:394\n59#4,3:417\n63#4:421\n59#4,3:444\n63#4:448\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.jvm.kt\nandroidx/collection/LongSparseArray\n*L\n92#1:244\n92#1:245,5\n99#1:250,11\n103#1:261,8\n106#1:269,8\n115#1:277,9\n118#1:286,5\n127#1:291,7\n138#1:298,9\n144#1:307,12\n144#1:319,18\n144#1:337,21\n150#1:358,2\n150#1:361\n161#1:362,5\n164#1:367,2\n164#1:369,18\n164#1:387\n171#1:388\n183#1:389\n183#1:393\n183#1:395,2\n183#1:397,18\n183#1:415\n195#1:416\n195#1:420\n195#1:422,2\n195#1:424,18\n195#1:442\n203#1:443\n203#1:447\n203#1:449,2\n203#1:451,18\n203#1:469,2\n209#1:471,2\n209#1:473,18\n209#1:491\n218#1:492,2\n218#1:494,18\n218#1:512,6\n221#1:518\n224#1:519\n227#1:520,8\n233#1:528,6\n233#1:534,18\n233#1:552,10\n241#1:562,21\n150#1:360\n183#1:390,3\n183#1:394\n195#1:417,3\n195#1:421\n203#1:444,3\n203#1:448\n*E\n"
    }
.end annotation


# instance fields
.field public synthetic a:Z
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic b:[J
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic c:[Ljava/lang/Object;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public synthetic d:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/collection/i1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lr/a;->b:[J

    iput-object p1, p0, Landroidx/collection/i1;->b:[J

    .line 4
    sget-object p1, Lr/a;->c:[Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    return-void

    .line 5
    :cond_0
    invoke-static {p1}, Lr/a;->f(I)I

    move-result p1

    .line 6
    new-array v0, p1, [J

    iput-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 7
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0xa

    .line 8
    :cond_0
    invoke-direct {p0, p1}, Landroidx/collection/i1;-><init>(I)V

    return-void
.end method


# virtual methods
.method public a(JLjava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 7
    add-int/lit8 v2, v0, -0x1

    .line 9
    aget-wide v2, v1, v2

    .line 11
    cmp-long v1, p1, v2

    .line 13
    if-gtz v1, :cond_0

    .line 15
    invoke-virtual {p0, p1, p2, p3}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 18
    return-void

    .line 19
    :cond_0
    iget-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 21
    if-eqz v1, :cond_4

    .line 23
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 25
    array-length v2, v1

    .line 26
    if-lt v0, v2, :cond_4

    .line 28
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 30
    const/4 v3, 0x0

    .line 31
    move v4, v3

    .line 32
    move v5, v4

    .line 33
    :goto_0
    if-ge v4, v0, :cond_3

    .line 35
    aget-object v6, v2, v4

    .line 37
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 40
    move-result-object v7

    .line 41
    if-eq v6, v7, :cond_2

    .line 43
    if-eq v4, v5, :cond_1

    .line 45
    aget-wide v7, v1, v4

    .line 47
    aput-wide v7, v1, v5

    .line 49
    aput-object v6, v2, v5

    .line 51
    const/4 v6, 0x0

    .line 52
    aput-object v6, v2, v4

    .line 54
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 56
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    iput-boolean v3, p0, Landroidx/collection/i1;->a:Z

    .line 61
    iput v5, p0, Landroidx/collection/i1;->d:I

    .line 63
    :cond_4
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 65
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 67
    array-length v1, v1

    .line 68
    if-lt v0, v1, :cond_5

    .line 70
    add-int/lit8 v1, v0, 0x1

    .line 72
    invoke-static {v1}, Lr/a;->f(I)I

    .line 75
    move-result v1

    .line 76
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 78
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 81
    move-result-object v2

    .line 82
    const-string v3, "copyOf(...)"

    .line 84
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    iput-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 89
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 91
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 94
    move-result-object v1

    .line 95
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    iput-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 100
    :cond_5
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 102
    aput-wide p1, v1, v0

    .line 104
    iget-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 106
    aput-object p3, p1, v0

    .line 108
    add-int/lit8 v0, v0, 0x1

    .line 110
    iput v0, p0, Landroidx/collection/i1;->d:I

    .line 112
    return-void
.end method

.method public b()V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 3
    iget-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 5
    const/4 v2, 0x0

    .line 6
    move v3, v2

    .line 7
    :goto_0
    if-ge v3, v0, :cond_0

    .line 9
    const/4 v4, 0x0

    .line 10
    aput-object v4, v1, v3

    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput v2, p0, Landroidx/collection/i1;->d:I

    .line 17
    iput-boolean v2, p0, Landroidx/collection/i1;->a:Z

    .line 19
    return-void
.end method

.method public c()Landroidx/collection/i1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/i1<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    const-string v1, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>"

    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    check-cast v0, Landroidx/collection/i1;

    .line 12
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, [J

    .line 20
    iput-object v1, v0, Landroidx/collection/i1;->b:[J

    .line 22
    iget-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, [Ljava/lang/Object;

    .line 30
    iput-object v1, v0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 32
    return-object v0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/i1;->c()Landroidx/collection/i1;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d(J)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/i1;->i(J)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public e(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/collection/i1;->j(Ljava/lang/Object;)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public f(J)V
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        message = "Alias for `remove(key)`."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "remove(key)"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 3
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_0

    .line 11
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    aget-object p2, p2, p1

    .line 15
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    if-eq p2, v0, :cond_0

    .line 21
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 23
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    aput-object v0, p2, p1

    .line 29
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Landroidx/collection/i1;->a:Z

    .line 32
    :cond_0
    return-void
.end method

.method public g(J)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 3
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    aget-object p2, p2, p1

    .line 15
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    if-ne p2, v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    aget-object p1, p2, p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 28
    return-object p1
.end method

.method public h(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 3
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_1

    .line 11
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    aget-object p2, p2, p1

    .line 15
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    if-ne p2, v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    aget-object p1, p2, p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    :goto_0
    return-object p3
.end method

.method public i(J)I
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 3
    if-eqz v0, :cond_3

    .line 5
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 7
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 9
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 11
    const/4 v3, 0x0

    .line 12
    move v4, v3

    .line 13
    move v5, v4

    .line 14
    :goto_0
    if-ge v4, v0, :cond_2

    .line 16
    aget-object v6, v2, v4

    .line 18
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 21
    move-result-object v7

    .line 22
    if-eq v6, v7, :cond_1

    .line 24
    if-eq v4, v5, :cond_0

    .line 26
    aget-wide v7, v1, v4

    .line 28
    aput-wide v7, v1, v5

    .line 30
    aput-object v6, v2, v5

    .line 32
    const/4 v6, 0x0

    .line 33
    aput-object v6, v2, v4

    .line 35
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iput-boolean v3, p0, Landroidx/collection/i1;->a:Z

    .line 42
    iput v5, p0, Landroidx/collection/i1;->d:I

    .line 44
    :cond_3
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 46
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 48
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 51
    move-result p1

    .line 52
    return p1
.end method

.method public j(Ljava/lang/Object;)I
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)I"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_3

    .line 6
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 8
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 10
    iget-object v3, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 12
    move v4, v1

    .line 13
    move v5, v4

    .line 14
    :goto_0
    if-ge v4, v0, :cond_2

    .line 16
    aget-object v6, v3, v4

    .line 18
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 21
    move-result-object v7

    .line 22
    if-eq v6, v7, :cond_1

    .line 24
    if-eq v4, v5, :cond_0

    .line 26
    aget-wide v7, v2, v4

    .line 28
    aput-wide v7, v2, v5

    .line 30
    aput-object v6, v3, v5

    .line 32
    const/4 v6, 0x0

    .line 33
    aput-object v6, v3, v4

    .line 35
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iput-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 42
    iput v5, p0, Landroidx/collection/i1;->d:I

    .line 44
    :cond_3
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 46
    :goto_1
    if-ge v1, v0, :cond_5

    .line 48
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 50
    aget-object v2, v2, v1

    .line 52
    if-ne v2, p1, :cond_4

    .line 54
    return v1

    .line 55
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 57
    goto :goto_1

    .line 58
    :cond_5
    const/4 p1, -0x1

    .line 59
    return p1
.end method

.method public k()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/i1;->v()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public l(I)J
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 6
    if-ge p1, v1, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v0

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_5

    .line 14
    iget-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 16
    if-eqz v1, :cond_4

    .line 18
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 20
    iget-object v3, p0, Landroidx/collection/i1;->b:[J

    .line 22
    iget-object v4, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    move v5, v0

    .line 25
    move v6, v5

    .line 26
    :goto_1
    if-ge v5, v1, :cond_3

    .line 28
    aget-object v7, v4, v5

    .line 30
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 33
    move-result-object v8

    .line 34
    if-eq v7, v8, :cond_2

    .line 36
    if-eq v5, v6, :cond_1

    .line 38
    aget-wide v8, v3, v5

    .line 40
    aput-wide v8, v3, v6

    .line 42
    aput-object v7, v4, v6

    .line 44
    aput-object v2, v4, v5

    .line 46
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 48
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iput-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 53
    iput v6, p0, Landroidx/collection/i1;->d:I

    .line 55
    :cond_4
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 57
    aget-wide v1, v0, p1

    .line 59
    return-wide v1

    .line 60
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    const-string v1, "Expected index to be within 0..size()-1, but was "

    .line 64
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lr/f;->c(Ljava/lang/String;)V

    .line 77
    throw v2
.end method

.method public m(JLjava/lang/Object;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 3
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 11
    iget-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    aput-object p3, p1, v0

    .line 15
    return-void

    .line 16
    :cond_0
    not-int v0, v0

    .line 17
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 19
    if-ge v0, v1, :cond_1

    .line 21
    iget-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 23
    aget-object v1, v1, v0

    .line 25
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    if-ne v1, v2, :cond_1

    .line 31
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 33
    aput-wide p1, v1, v0

    .line 35
    iget-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 37
    aput-object p3, p1, v0

    .line 39
    return-void

    .line 40
    :cond_1
    iget-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 42
    if-eqz v1, :cond_5

    .line 44
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 46
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 48
    array-length v3, v2

    .line 49
    if-lt v1, v3, :cond_5

    .line 51
    iget-object v0, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 53
    const/4 v3, 0x0

    .line 54
    move v4, v3

    .line 55
    move v5, v4

    .line 56
    :goto_0
    if-ge v4, v1, :cond_4

    .line 58
    aget-object v6, v0, v4

    .line 60
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 63
    move-result-object v7

    .line 64
    if-eq v6, v7, :cond_3

    .line 66
    if-eq v4, v5, :cond_2

    .line 68
    aget-wide v7, v2, v4

    .line 70
    aput-wide v7, v2, v5

    .line 72
    aput-object v6, v0, v5

    .line 74
    const/4 v6, 0x0

    .line 75
    aput-object v6, v0, v4

    .line 77
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 79
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    iput-boolean v3, p0, Landroidx/collection/i1;->a:Z

    .line 84
    iput v5, p0, Landroidx/collection/i1;->d:I

    .line 86
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 88
    invoke-static {v0, v5, p1, p2}, Lr/a;->b([JIJ)I

    .line 91
    move-result v0

    .line 92
    not-int v0, v0

    .line 93
    :cond_5
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 95
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 97
    array-length v2, v2

    .line 98
    if-lt v1, v2, :cond_6

    .line 100
    add-int/lit8 v1, v1, 0x1

    .line 102
    invoke-static {v1}, Lr/a;->f(I)I

    .line 105
    move-result v1

    .line 106
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 108
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 111
    move-result-object v2

    .line 112
    const-string v3, "copyOf(...)"

    .line 114
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    iput-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 119
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 121
    invoke-static {v2, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 124
    move-result-object v1

    .line 125
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    iput-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 130
    :cond_6
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 132
    sub-int v2, v1, v0

    .line 134
    if-eqz v2, :cond_7

    .line 136
    iget-object v2, p0, Landroidx/collection/i1;->b:[J

    .line 138
    add-int/lit8 v3, v0, 0x1

    .line 140
    invoke-static {v2, v2, v3, v0, v1}, Lkotlin/collections/ArraysKt;->A0([J[JIII)[J

    .line 143
    iget-object v1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 145
    iget v2, p0, Landroidx/collection/i1;->d:I

    .line 147
    invoke-static {v1, v1, v3, v0, v2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 150
    :cond_7
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 152
    aput-wide p1, v1, v0

    .line 154
    iget-object p1, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 156
    aput-object p3, p1, v0

    .line 158
    iget p1, p0, Landroidx/collection/i1;->d:I

    .line 160
    add-int/lit8 p1, p1, 0x1

    .line 162
    iput p1, p0, Landroidx/collection/i1;->d:I

    .line 164
    return-void
.end method

.method public n(Landroidx/collection/i1;)V
    .locals 5
    .param p1    # Landroidx/collection/i1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/i1<",
            "+TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/collection/i1;->v()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    invoke-virtual {p1, v1}, Landroidx/collection/i1;->l(I)J

    .line 16
    move-result-wide v2

    .line 17
    invoke-virtual {p1, v1}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0, v2, v3, v4}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/i1;->g(J)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Landroidx/collection/i1;->m(JLjava/lang/Object;)V

    .line 10
    :cond_0
    return-object v0
.end method

.method public p(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->b:[J

    .line 3
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 5
    invoke-static {v0, v1, p1, p2}, Lr/a;->b([JIJ)I

    .line 8
    move-result p1

    .line 9
    if-ltz p1, :cond_0

    .line 11
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    aget-object p2, p2, p1

    .line 15
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    if-eq p2, v0, :cond_0

    .line 21
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 23
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    aput-object v0, p2, p1

    .line 29
    const/4 p1, 0x1

    .line 30
    iput-boolean p1, p0, Landroidx/collection/i1;->a:Z

    .line 32
    :cond_0
    return-void
.end method

.method public q(JLjava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/i1;->i(J)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    invoke-virtual {p0, p1}, Landroidx/collection/i1;->r(I)V

    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public r(I)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 3
    aget-object v0, v0, p1

    .line 5
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 13
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    aput-object v1, v0, p1

    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, Landroidx/collection/i1;->a:Z

    .line 22
    :cond_0
    return-void
.end method

.method public s(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/i1;->i(J)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 9
    aget-object v0, p2, p1

    .line 11
    aput-object p3, p2, p1

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public t(JLjava/lang/Object;Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTE;TE;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/collection/i1;->i(J)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 9
    aget-object p2, p2, p1

    .line 11
    invoke-static {p2, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p2

    .line 15
    if-eqz p2, :cond_0

    .line 17
    iget-object p2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 19
    aput-object p4, p2, p1

    .line 21
    const/4 p1, 0x1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/i1;->v()I

    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 7
    const-string v0, "{}"

    .line 9
    return-object v0

    .line 10
    :cond_0
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 12
    mul-int/lit8 v0, v0, 0x1c

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 19
    const/16 v0, 0x7b

    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 26
    const/4 v2, 0x0

    .line 27
    :goto_0
    if-ge v2, v0, :cond_3

    .line 29
    if-lez v2, :cond_1

    .line 31
    const-string v3, ", "

    .line 33
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    :cond_1
    invoke-virtual {p0, v2}, Landroidx/collection/i1;->l(I)J

    .line 39
    move-result-wide v3

    .line 40
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 43
    const/16 v3, 0x3d

    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p0, v2}, Landroidx/collection/i1;->w(I)Ljava/lang/Object;

    .line 51
    move-result-object v3

    .line 52
    if-eq v3, v1, :cond_2

    .line 54
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const-string v3, "(this Map)"

    .line 60
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    const/16 v0, 0x7d

    .line 68
    const-string v2, "toString(...)"

    .line 70
    invoke-static {v1, v0, v2}, Landroidx/collection/c;->a(Ljava/lang/StringBuilder;CLjava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    return-object v0
.end method

.method public u(ILjava/lang/Object;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 6
    if-ge p1, v1, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v0

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_5

    .line 14
    iget-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 16
    if-eqz v1, :cond_4

    .line 18
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 20
    iget-object v3, p0, Landroidx/collection/i1;->b:[J

    .line 22
    iget-object v4, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    move v5, v0

    .line 25
    move v6, v5

    .line 26
    :goto_1
    if-ge v5, v1, :cond_3

    .line 28
    aget-object v7, v4, v5

    .line 30
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 33
    move-result-object v8

    .line 34
    if-eq v7, v8, :cond_2

    .line 36
    if-eq v5, v6, :cond_1

    .line 38
    aget-wide v8, v3, v5

    .line 40
    aput-wide v8, v3, v6

    .line 42
    aput-object v7, v4, v6

    .line 44
    aput-object v2, v4, v5

    .line 46
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 48
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iput-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 53
    iput v6, p0, Landroidx/collection/i1;->d:I

    .line 55
    :cond_4
    iget-object v0, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 57
    aput-object p2, v0, p1

    .line 59
    return-void

    .line 60
    :cond_5
    new-instance p2, Ljava/lang/StringBuilder;

    .line 62
    const-string v0, "Expected index to be within 0..size()-1, but was "

    .line 64
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lr/f;->c(Ljava/lang/String;)V

    .line 77
    throw v2
.end method

.method public v()I
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 3
    if-eqz v0, :cond_3

    .line 5
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 7
    iget-object v1, p0, Landroidx/collection/i1;->b:[J

    .line 9
    iget-object v2, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 11
    const/4 v3, 0x0

    .line 12
    move v4, v3

    .line 13
    move v5, v4

    .line 14
    :goto_0
    if-ge v4, v0, :cond_2

    .line 16
    aget-object v6, v2, v4

    .line 18
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 21
    move-result-object v7

    .line 22
    if-eq v6, v7, :cond_1

    .line 24
    if-eq v4, v5, :cond_0

    .line 26
    aget-wide v7, v1, v4

    .line 28
    aput-wide v7, v1, v5

    .line 30
    aput-object v6, v2, v5

    .line 32
    const/4 v6, 0x0

    .line 33
    aput-object v6, v2, v4

    .line 35
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 37
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iput-boolean v3, p0, Landroidx/collection/i1;->a:Z

    .line 42
    iput v5, p0, Landroidx/collection/i1;->d:I

    .line 44
    :cond_3
    iget v0, p0, Landroidx/collection/i1;->d:I

    .line 46
    return v0
.end method

.method public w(I)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_0

    .line 4
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 6
    if-ge p1, v1, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v1, v0

    .line 11
    :goto_0
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_5

    .line 14
    iget-boolean v1, p0, Landroidx/collection/i1;->a:Z

    .line 16
    if-eqz v1, :cond_4

    .line 18
    iget v1, p0, Landroidx/collection/i1;->d:I

    .line 20
    iget-object v3, p0, Landroidx/collection/i1;->b:[J

    .line 22
    iget-object v4, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 24
    move v5, v0

    .line 25
    move v6, v5

    .line 26
    :goto_1
    if-ge v5, v1, :cond_3

    .line 28
    aget-object v7, v4, v5

    .line 30
    invoke-static {}, Landroidx/collection/j1;->a()Ljava/lang/Object;

    .line 33
    move-result-object v8

    .line 34
    if-eq v7, v8, :cond_2

    .line 36
    if-eq v5, v6, :cond_1

    .line 38
    aget-wide v8, v3, v5

    .line 40
    aput-wide v8, v3, v6

    .line 42
    aput-object v7, v4, v6

    .line 44
    aput-object v2, v4, v5

    .line 46
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 48
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    iput-boolean v0, p0, Landroidx/collection/i1;->a:Z

    .line 53
    iput v6, p0, Landroidx/collection/i1;->d:I

    .line 55
    :cond_4
    iget-object v0, p0, Landroidx/collection/i1;->c:[Ljava/lang/Object;

    .line 57
    aget-object p1, v0, p1

    .line 59
    return-object p1

    .line 60
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    const-string v1, "Expected index to be within 0..size()-1, but was "

    .line 64
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    move-result-object p1

    .line 74
    invoke-static {p1}, Lr/f;->c(Ljava/lang/String;)V

    .line 77
    throw v2
.end method
