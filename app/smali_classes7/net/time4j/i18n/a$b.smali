.class Lnet/time4j/i18n/a$b;
.super Lnet/time4j/format/p;
.source "DefaultPluralProviderSPI.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/i18n/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# instance fields
.field private final g:I


# direct methods
.method private constructor <init>(I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lnet/time4j/format/p;-><init>()V

    .line 3
    iput p1, p0, Lnet/time4j/i18n/a$b;->g:I

    return-void
.end method

.method synthetic constructor <init>(ILnet/time4j/i18n/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/i18n/a$b;-><init>(I)V

    return-void
.end method


# virtual methods
.method public e(J)Lnet/time4j/format/n;
    .locals 34

    .prologue
    move-object/from16 v0, p0

    .line 1
    iget v1, v0, Lnet/time4j/i18n/a$b;->g:I

    const-wide/16 v2, 0x5

    const-wide/16 v4, 0x63

    const-wide/16 v6, 0x6

    const-wide/16 v8, 0xd

    const-wide/16 v10, 0xe

    const-wide/16 v12, 0x9

    const-wide/16 v14, 0xc

    const-wide/16 v16, 0x13

    const-wide/16 v18, 0x4

    const-wide/16 v20, 0x3

    const-wide/16 v22, 0xb

    const-wide/16 v24, 0x64

    const-wide/16 v26, 0x0

    const-wide/16 v28, 0xa

    const-wide/16 v30, 0x2

    const-wide/16 v32, 0x1

    packed-switch v1, :pswitch_data_0

    .line 2
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_0
    cmp-long v1, p1, v26

    if-nez v1, :cond_0

    .line 3
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    :cond_0
    cmp-long v1, p1, v32

    if-nez v1, :cond_1

    .line 4
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 5
    :cond_1
    rem-long v1, p1, v24

    cmp-long v3, v1, v30

    if-eqz v3, :cond_7

    const-wide/16 v3, 0x16

    cmp-long v3, v1, v3

    if-eqz v3, :cond_7

    const-wide/16 v3, 0x2a

    cmp-long v3, v1, v3

    if-eqz v3, :cond_7

    const-wide/16 v3, 0x3e

    cmp-long v3, v1, v3

    if-eqz v3, :cond_7

    const-wide/16 v3, 0x52

    cmp-long v3, v1, v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    cmp-long v3, v1, v20

    if-eqz v3, :cond_6

    const-wide/16 v3, 0x17

    cmp-long v3, v1, v3

    if-eqz v3, :cond_6

    const-wide/16 v3, 0x2b

    cmp-long v3, v1, v3

    if-eqz v3, :cond_6

    const-wide/16 v3, 0x3f

    cmp-long v3, v1, v3

    if-eqz v3, :cond_6

    const-wide/16 v3, 0x53

    cmp-long v3, v1, v3

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    cmp-long v3, v1, v32

    if-eqz v3, :cond_5

    const-wide/16 v3, 0x15

    cmp-long v3, v1, v3

    if-eqz v3, :cond_5

    const-wide/16 v3, 0x29

    cmp-long v3, v1, v3

    if-eqz v3, :cond_5

    const-wide/16 v3, 0x3d

    cmp-long v3, v1, v3

    if-eqz v3, :cond_5

    const-wide/16 v3, 0x51

    cmp-long v1, v1, v3

    if-nez v1, :cond_4

    goto :goto_0

    .line 6
    :cond_4
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 7
    :cond_5
    :goto_0
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 8
    :cond_6
    :goto_1
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 9
    :cond_7
    :goto_2
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    .line 10
    :pswitch_1
    rem-long v1, p1, v24

    cmp-long v3, v1, v32

    if-nez v3, :cond_8

    .line 11
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_8
    cmp-long v3, v1, v30

    if-nez v3, :cond_9

    .line 12
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_9
    cmp-long v3, v1, v20

    if-eqz v3, :cond_b

    cmp-long v1, v1, v18

    if-nez v1, :cond_a

    goto :goto_3

    .line 13
    :cond_a
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 14
    :cond_b
    :goto_3
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :pswitch_2
    cmp-long v1, p1, v26

    if-nez v1, :cond_c

    .line 15
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    :cond_c
    cmp-long v1, p1, v32

    if-nez v1, :cond_d

    .line 16
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_d
    cmp-long v1, p1, v30

    if-nez v1, :cond_e

    .line 17
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_e
    cmp-long v1, p1, v20

    if-nez v1, :cond_f

    .line 18
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :cond_f
    cmp-long v1, p1, v6

    if-nez v1, :cond_10

    .line 19
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 20
    :cond_10
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_3
    cmp-long v1, p1, v26

    if-nez v1, :cond_11

    .line 21
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    :cond_11
    cmp-long v1, p1, v32

    if-nez v1, :cond_12

    .line 22
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_12
    cmp-long v1, p1, v30

    if-nez v1, :cond_13

    .line 23
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    .line 24
    :cond_13
    rem-long v1, p1, v24

    cmp-long v3, v1, v20

    if-ltz v3, :cond_14

    cmp-long v3, v1, v28

    if-gtz v3, :cond_14

    .line 25
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :cond_14
    cmp-long v3, v1, v22

    if-ltz v3, :cond_15

    cmp-long v1, v1, v4

    if-gtz v1, :cond_15

    .line 26
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 27
    :cond_15
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 28
    :pswitch_4
    rem-long v1, p1, v28

    .line 29
    rem-long v3, p1, v24

    cmp-long v5, v1, v32

    if-nez v5, :cond_16

    .line 30
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_16
    cmp-long v1, v1, v30

    if-nez v1, :cond_17

    .line 31
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_17
    cmp-long v1, v3, v26

    if-eqz v1, :cond_19

    const-wide/16 v1, 0x14

    cmp-long v1, v3, v1

    if-eqz v1, :cond_19

    const-wide/16 v1, 0x28

    cmp-long v1, v3, v1

    if-eqz v1, :cond_19

    const-wide/16 v1, 0x3c

    cmp-long v1, v3, v1

    if-eqz v1, :cond_19

    const-wide/16 v1, 0x50

    cmp-long v1, v3, v1

    if-nez v1, :cond_18

    goto :goto_4

    .line 32
    :cond_18
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 33
    :cond_19
    :goto_4
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :pswitch_5
    cmp-long v1, p1, v32

    if-nez v1, :cond_1a

    .line 34
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_1a
    cmp-long v1, p1, v30

    if-nez v1, :cond_1b

    .line 35
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_1b
    cmp-long v1, p1, v20

    if-ltz v1, :cond_1c

    cmp-long v1, p1, v6

    if-gtz v1, :cond_1c

    .line 36
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :cond_1c
    const-wide/16 v1, 0x7

    cmp-long v1, p1, v1

    if-ltz v1, :cond_1d

    cmp-long v1, p1, v28

    if-gtz v1, :cond_1d

    .line 37
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 38
    :cond_1d
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 39
    :pswitch_6
    rem-long v1, p1, v28

    .line 40
    rem-long v6, p1, v24

    cmp-long v3, v1, v32

    if-nez v3, :cond_1e

    cmp-long v3, v6, v22

    if-eqz v3, :cond_1e

    const-wide/16 v8, 0x47

    cmp-long v3, v6, v8

    if-eqz v3, :cond_1e

    const-wide/16 v8, 0x5b

    cmp-long v3, v6, v8

    if-eqz v3, :cond_1e

    .line 41
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_1e
    cmp-long v3, v1, v30

    if-nez v3, :cond_1f

    cmp-long v3, v6, v14

    if-eqz v3, :cond_1f

    const-wide/16 v8, 0x48

    cmp-long v3, v6, v8

    if-eqz v3, :cond_1f

    const-wide/16 v8, 0x5c

    cmp-long v3, v6, v8

    if-eqz v3, :cond_1f

    .line 42
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_1f
    cmp-long v3, v1, v20

    if-eqz v3, :cond_20

    cmp-long v3, v1, v18

    if-eqz v3, :cond_20

    cmp-long v1, v1, v12

    if-nez v1, :cond_23

    :cond_20
    cmp-long v1, v6, v28

    if-ltz v1, :cond_21

    cmp-long v1, v6, v16

    if-lez v1, :cond_23

    :cond_21
    const-wide/16 v1, 0x46

    cmp-long v1, v6, v1

    if-ltz v1, :cond_22

    const-wide/16 v1, 0x4f

    cmp-long v1, v6, v1

    if-lez v1, :cond_23

    :cond_22
    const-wide/16 v1, 0x5a

    cmp-long v1, v6, v1

    if-ltz v1, :cond_25

    cmp-long v1, v6, v4

    if-lez v1, :cond_23

    goto :goto_5

    :cond_23
    cmp-long v1, p1, v26

    if-eqz v1, :cond_24

    const-wide/32 v1, 0xf4240

    .line 43
    rem-long v1, p1, v1

    cmp-long v1, v1, v26

    if-nez v1, :cond_24

    .line 44
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 45
    :cond_24
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 46
    :cond_25
    :goto_5
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :pswitch_7
    cmp-long v1, p1, v32

    if-nez v1, :cond_26

    .line 47
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 48
    :cond_26
    rem-long v1, p1, v24

    cmp-long v3, p1, v26

    if-eqz v3, :cond_29

    cmp-long v3, v1, v30

    if-ltz v3, :cond_27

    cmp-long v3, v1, v28

    if-gtz v3, :cond_27

    goto :goto_6

    :cond_27
    cmp-long v3, v1, v22

    if-ltz v3, :cond_28

    cmp-long v1, v1, v16

    if-gtz v1, :cond_28

    .line 49
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 50
    :cond_28
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 51
    :cond_29
    :goto_6
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 52
    :pswitch_8
    rem-long v1, p1, v28

    .line 53
    rem-long v3, p1, v24

    cmp-long v5, v1, v32

    if-nez v5, :cond_2b

    cmp-long v5, v3, v22

    if-ltz v5, :cond_2a

    cmp-long v5, v3, v16

    if-lez v5, :cond_2b

    .line 54
    :cond_2a
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_2b
    cmp-long v5, v1, v30

    if-ltz v5, :cond_2d

    cmp-long v1, v1, v12

    if-gtz v1, :cond_2d

    cmp-long v1, v3, v22

    if-ltz v1, :cond_2c

    cmp-long v1, v3, v16

    if-lez v1, :cond_2d

    .line 55
    :cond_2c
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 56
    :cond_2d
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 57
    :pswitch_9
    rem-long v4, p1, v28

    .line 58
    rem-long v6, p1, v24

    cmp-long v1, v4, v32

    if-nez v1, :cond_2e

    cmp-long v1, v6, v22

    if-eqz v1, :cond_2e

    .line 59
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_2e
    cmp-long v1, v4, v30

    if-ltz v1, :cond_2f

    cmp-long v1, v4, v18

    if-gtz v1, :cond_2f

    cmp-long v1, v6, v14

    if-eqz v1, :cond_2f

    cmp-long v1, v6, v8

    if-eqz v1, :cond_2f

    cmp-long v1, v6, v10

    if-eqz v1, :cond_2f

    .line 60
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :cond_2f
    cmp-long v1, v4, v26

    if-eqz v1, :cond_32

    cmp-long v1, v4, v2

    if-ltz v1, :cond_30

    cmp-long v1, v4, v12

    if-lez v1, :cond_32

    :cond_30
    cmp-long v1, v6, v22

    if-ltz v1, :cond_31

    cmp-long v1, v6, v10

    if-gtz v1, :cond_31

    goto :goto_7

    .line 61
    :cond_31
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 62
    :cond_32
    :goto_7
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    :pswitch_a
    cmp-long v1, p1, v32

    if-nez v1, :cond_33

    .line 63
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 64
    :cond_33
    rem-long v4, p1, v28

    .line 65
    rem-long v6, p1, v24

    cmp-long v1, v4, v30

    if-ltz v1, :cond_34

    cmp-long v1, v4, v18

    if-gtz v1, :cond_34

    cmp-long v1, v6, v14

    if-eqz v1, :cond_34

    cmp-long v1, v6, v8

    if-eqz v1, :cond_34

    cmp-long v1, v6, v10

    if-eqz v1, :cond_34

    .line 66
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :cond_34
    cmp-long v1, v4, v26

    if-ltz v1, :cond_35

    cmp-long v1, v4, v32

    if-lez v1, :cond_37

    :cond_35
    cmp-long v1, v4, v2

    if-ltz v1, :cond_36

    cmp-long v1, v4, v12

    if-lez v1, :cond_37

    :cond_36
    cmp-long v1, v6, v14

    if-ltz v1, :cond_38

    cmp-long v1, v6, v10

    if-gtz v1, :cond_38

    .line 67
    :cond_37
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 68
    :cond_38
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_b
    cmp-long v1, p1, v32

    if-nez v1, :cond_39

    .line 69
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_39
    cmp-long v1, p1, v30

    if-ltz v1, :cond_3a

    cmp-long v1, p1, v18

    if-gtz v1, :cond_3a

    .line 70
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 71
    :cond_3a
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_c
    cmp-long v1, p1, v32

    if-nez v1, :cond_3b

    .line 72
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_3b
    cmp-long v1, p1, v30

    if-nez v1, :cond_3c

    .line 73
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_3c
    cmp-long v1, p1, v22

    if-ltz v1, :cond_3d

    .line 74
    rem-long v1, p1, v28

    cmp-long v1, v1, v26

    if-nez v1, :cond_3d

    .line 75
    sget-object v1, Lnet/time4j/format/n;->MANY:Lnet/time4j/format/n;

    return-object v1

    .line 76
    :cond_3d
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 77
    :pswitch_d
    rem-long v1, p1, v24

    cmp-long v3, v1, v32

    if-nez v3, :cond_3e

    .line 78
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_3e
    cmp-long v3, v1, v30

    if-nez v3, :cond_3f

    .line 79
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    :cond_3f
    cmp-long v3, v1, v20

    if-eqz v3, :cond_41

    cmp-long v1, v1, v18

    if-nez v1, :cond_40

    goto :goto_8

    .line 80
    :cond_40
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 81
    :cond_41
    :goto_8
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    :pswitch_e
    cmp-long v1, p1, v32

    if-eqz v1, :cond_48

    cmp-long v1, p1, v22

    if-nez v1, :cond_42

    goto :goto_a

    :cond_42
    cmp-long v1, p1, v30

    if-eqz v1, :cond_47

    cmp-long v1, p1, v14

    if-nez v1, :cond_43

    goto :goto_9

    :cond_43
    cmp-long v1, p1, v20

    if-ltz v1, :cond_44

    cmp-long v1, p1, v28

    if-lez v1, :cond_45

    :cond_44
    cmp-long v1, p1, v8

    if-ltz v1, :cond_46

    cmp-long v1, p1, v16

    if-gtz v1, :cond_46

    .line 82
    :cond_45
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 83
    :cond_46
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 84
    :cond_47
    :goto_9
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    .line 85
    :cond_48
    :goto_a
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 86
    :pswitch_f
    rem-long v1, p1, v24

    .line 87
    rem-long v3, p1, v28

    cmp-long v5, v3, v32

    if-nez v5, :cond_49

    cmp-long v5, v1, v22

    if-eqz v5, :cond_49

    .line 88
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_49
    cmp-long v5, v3, v30

    if-ltz v5, :cond_4a

    cmp-long v3, v3, v18

    if-gtz v3, :cond_4a

    cmp-long v3, v1, v14

    if-eqz v3, :cond_4a

    cmp-long v3, v1, v8

    if-eqz v3, :cond_4a

    cmp-long v1, v1, v10

    if-eqz v1, :cond_4a

    .line 89
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 90
    :cond_4a
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_10
    cmp-long v1, p1, v32

    if-nez v1, :cond_4b

    .line 91
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_4b
    cmp-long v1, p1, v26

    if-nez v1, :cond_4c

    .line 92
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 93
    :cond_4c
    rem-long v1, p1, v24

    cmp-long v3, v1, v30

    if-ltz v3, :cond_4d

    cmp-long v1, v1, v16

    if-gtz v1, :cond_4d

    .line 94
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 95
    :cond_4d
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_11
    cmp-long v1, p1, v26

    if-eqz v1, :cond_50

    cmp-long v1, p1, v32

    if-nez v1, :cond_4e

    goto :goto_b

    :cond_4e
    cmp-long v1, p1, v30

    if-ltz v1, :cond_4f

    cmp-long v1, p1, v28

    if-gtz v1, :cond_4f

    .line 96
    sget-object v1, Lnet/time4j/format/n;->FEW:Lnet/time4j/format/n;

    return-object v1

    .line 97
    :cond_4f
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 98
    :cond_50
    :goto_b
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :pswitch_12
    cmp-long v1, p1, v32

    if-nez v1, :cond_51

    .line 99
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_51
    cmp-long v1, p1, v30

    if-nez v1, :cond_52

    .line 100
    sget-object v1, Lnet/time4j/format/n;->TWO:Lnet/time4j/format/n;

    return-object v1

    .line 101
    :cond_52
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_13
    cmp-long v1, p1, v26

    if-nez v1, :cond_53

    .line 102
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    :cond_53
    cmp-long v1, p1, v32

    if-nez v1, :cond_54

    .line 103
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 104
    :cond_54
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 105
    :pswitch_14
    rem-long v1, p1, v28

    cmp-long v3, v1, v26

    if-nez v3, :cond_55

    .line 106
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    .line 107
    :cond_55
    rem-long v3, p1, v24

    cmp-long v5, v3, v22

    if-ltz v5, :cond_56

    cmp-long v3, v3, v16

    if-gtz v3, :cond_56

    .line 108
    sget-object v1, Lnet/time4j/format/n;->ZERO:Lnet/time4j/format/n;

    return-object v1

    :cond_56
    cmp-long v1, v1, v32

    if-nez v1, :cond_57

    .line 109
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 110
    :cond_57
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_15
    cmp-long v1, p1, v32

    if-ltz v1, :cond_58

    cmp-long v1, p1, v20

    if-gtz v1, :cond_58

    .line 111
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 112
    :cond_58
    rem-long v1, p1, v28

    cmp-long v3, v1, v18

    if-eqz v3, :cond_5a

    cmp-long v3, v1, v6

    if-eqz v3, :cond_5a

    cmp-long v1, v1, v12

    if-nez v1, :cond_59

    goto :goto_c

    .line 113
    :cond_59
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 114
    :cond_5a
    :goto_c
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 115
    :pswitch_16
    rem-long v1, p1, v28

    cmp-long v1, v1, v32

    if-nez v1, :cond_5b

    rem-long v1, p1, v24

    cmp-long v1, v1, v22

    if-eqz v1, :cond_5b

    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_5b
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 116
    :pswitch_17
    rem-long v1, p1, v28

    cmp-long v1, v1, v32

    if-nez v1, :cond_5c

    rem-long v1, p1, v24

    cmp-long v1, v1, v22

    if-eqz v1, :cond_5c

    .line 117
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    .line 118
    :cond_5c
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :pswitch_18
    cmp-long v1, p1, v26

    if-eqz v1, :cond_5e

    cmp-long v1, p1, v32

    if-eqz v1, :cond_5e

    cmp-long v1, p1, v22

    if-ltz v1, :cond_5d

    cmp-long v1, p1, v4

    if-gtz v1, :cond_5d

    goto :goto_d

    .line 119
    :cond_5d
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 120
    :cond_5e
    :goto_d
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :pswitch_19
    cmp-long v1, p1, v26

    if-eqz v1, :cond_60

    cmp-long v1, p1, v32

    if-nez v1, :cond_5f

    goto :goto_e

    .line 121
    :cond_5f
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    :cond_60
    :goto_e
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :pswitch_1a
    cmp-long v1, p1, v32

    if-nez v1, :cond_61

    .line 122
    sget-object v1, Lnet/time4j/format/n;->ONE:Lnet/time4j/format/n;

    return-object v1

    :cond_61
    sget-object v1, Lnet/time4j/format/n;->OTHER:Lnet/time4j/format/n;

    return-object v1

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f()Lnet/time4j/format/k;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/k;->CARDINALS:Lnet/time4j/format/k;

    .line 3
    return-object v0
.end method
