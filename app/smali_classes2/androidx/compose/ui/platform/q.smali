.class public final Landroidx/compose/ui/platform/q;
.super Landroidx/core/view/a;
.source "AndroidComposeViewAccessibilityDelegateCompat.android.kt"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;
.implements Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/platform/q$a;,
        Landroidx/compose/ui/platform/q$b;,
        Landroidx/compose/ui/platform/q$c;,
        Landroidx/compose/ui/platform/q$d;,
        Landroidx/compose/ui/platform/q$e;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntList.kt\nandroidx/collection/IntList\n+ 13 IntList.kt\nandroidx/collection/IntListKt\n+ 14 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 17 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 18 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 19 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 20 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 21 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 22 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 23 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 24 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 25 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 26 IntSet.kt\nandroidx/collection/IntSet\n+ 27 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 28 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,3654:1\n111#2,2:3655\n65#2:3694\n69#2:3697\n65#2:3700\n69#2:3703\n65#2:3771\n69#2:3774\n65#2:3776\n69#2:3779\n65#2:3900\n69#2:3903\n65#2:3906\n69#2:3909\n397#3,3:3657\n354#3,6:3660\n364#3,3:3667\n367#3,9:3671\n400#3:3680\n425#3:3709\n382#3,4:3988\n354#3,6:3992\n364#3,3:3999\n367#3,9:4003\n386#3:4012\n390#3,3:4013\n354#3,6:4016\n364#3,3:4023\n367#3,2:4027\n370#3,6:4068\n393#3:4074\n425#3:4080\n425#3:4111\n1399#4:3666\n1270#4:3670\n1399#4:3721\n1270#4:3725\n1399#4:3804\n1270#4:3808\n1399#4:3973\n1270#4:3977\n1399#4:3998\n1270#4:4002\n1399#4:4022\n1270#4:4026\n1399#4:4044\n1270#4:4048\n1399#4:4093\n1270#4:4097\n78#5,5:3681\n78#5,5:4029\n30#6:3686\n30#6:3690\n30#6:3782\n30#6:3786\n30#6:3892\n30#6:3896\n30#6:3941\n53#7,3:3687\n53#7,3:3691\n60#7:3695\n70#7:3698\n60#7:3701\n70#7:3704\n60#7:3761\n70#7:3764\n60#7:3772\n70#7:3775\n60#7:3777\n70#7:3780\n53#7,3:3783\n53#7,3:3787\n53#7,3:3893\n53#7,3:3897\n60#7:3901\n70#7:3904\n60#7:3907\n70#7:3910\n60#7:3913\n70#7:3916\n60#7:3919\n70#7:3922\n60#7:3925\n70#7:3928\n60#7:3931\n70#7:3934\n53#7,3:3942\n23#8:3696\n23#8:3699\n23#8:3702\n23#8:3705\n23#8:3762\n23#8:3765\n23#8:3773\n23#8:3778\n23#8:3781\n23#8:3902\n23#8:3905\n23#8:3908\n23#8:3911\n23#8:3914\n23#8:3917\n23#8:3920\n23#8:3923\n23#8:3926\n23#8:3929\n23#8:3932\n23#8:3935\n35#9,3:3706\n39#9:3710\n35#9,3:3745\n39#9:3749\n71#9,5:3750\n71#9,5:3755\n35#9,5:3766\n35#9,5:4051\n35#9,5:4056\n35#9,3:4077\n39#9:4081\n35#9,3:4108\n39#9:4112\n231#10,3:3711\n200#10,7:3714\n211#10,3:3722\n214#10,2:3726\n217#10,6:3729\n234#10:3735\n231#10,3:3794\n200#10,7:3797\n211#10,3:3805\n214#10,9:3809\n234#10:3818\n1#11:3728\n65#12:3736\n65#12:3737\n237#12,6:3739\n905#13:3738\n438#14:3748\n57#15:3760\n61#15:3763\n37#16:3790\n36#16,3:3791\n91#17:3819\n91#17:3945\n91#17:3946\n628#18,11:3820\n654#18,3:3831\n639#18,2:3834\n642#18,2:3886\n657#18,3:3888\n644#18:3891\n573#19:3836\n586#19,12:3837\n602#19,2:3850\n604#19,8:3855\n612#19,9:3866\n621#19,8:3878\n247#20:3849\n240#21,3:3852\n243#21,3:3875\n1107#22:3863\n1085#22,2:3864\n48#23:3912\n53#23:3915\n48#23:3918\n53#23:3921\n48#23:3924\n53#23:3927\n48#23:3930\n53#23:3933\n36#24,5:3936\n27#25,5:3947\n27#25,5:3952\n27#25,5:3957\n27#25,5:4113\n27#25,5:4118\n255#26,4:3962\n225#26,7:3966\n236#26,3:3974\n239#26,9:3978\n259#26:3987\n255#26,4:4082\n225#26,7:4086\n236#26,3:4094\n239#26,9:4098\n259#26:4107\n357#27,4:4034\n329#27,6:4038\n339#27,3:4045\n342#27,2:4049\n345#27,6:4061\n361#27:4067\n138#28,2:4075\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n469#1:3655,2\n606#1:3694\n607#1:3697\n608#1:3700\n609#1:3703\n1834#1:3771\n1834#1:3774\n1857#1:3776\n1858#1:3779\n2134#1:3900\n2135#1:3903\n2136#1:3906\n2137#1:3909\n478#1:3657,3\n478#1:3660,6\n478#1:3667,3\n478#1:3671,9\n478#1:3680\n670#1:3709\n2546#1:3988,4\n2546#1:3992,6\n2546#1:3999,3\n2546#1:4003,9\n2546#1:4012\n2569#1:4013,3\n2569#1:4016,6\n2569#1:4023,3\n2569#1:4027,2\n2569#1:4068,6\n2569#1:4074\n3058#1:4080\n3077#1:4111\n478#1:3666\n478#1:3670\n949#1:3721\n949#1:3725\n2035#1:3804\n2035#1:3808\n2528#1:3973\n2528#1:3977\n2546#1:3998\n2546#1:4002\n2569#1:4022\n2569#1:4026\n2580#1:4044\n2580#1:4048\n3068#1:4093\n3068#1:4097\n549#1:3681,5\n2574#1:4029,5\n600#1:3686\n601#1:3690\n1871#1:3782\n1906#1:3786\n2128#1:3892\n2130#1:3896\n2253#1:3941\n600#1:3687,3\n601#1:3691,3\n606#1:3695\n607#1:3698\n608#1:3701\n609#1:3704\n1552#1:3761\n1587#1:3764\n1834#1:3772\n1834#1:3775\n1857#1:3777\n1858#1:3780\n1871#1:3783,3\n1906#1:3787,3\n2128#1:3893,3\n2130#1:3897,3\n2134#1:3901\n2135#1:3904\n2136#1:3907\n2137#1:3910\n2159#1:3913\n2160#1:3916\n2161#1:3919\n2162#1:3922\n2163#1:3925\n2164#1:3928\n2165#1:3931\n2166#1:3934\n2253#1:3942,3\n606#1:3696\n607#1:3699\n608#1:3702\n609#1:3705\n1552#1:3762\n1587#1:3765\n1834#1:3773\n1857#1:3778\n1858#1:3781\n2134#1:3902\n2135#1:3905\n2136#1:3908\n2137#1:3911\n2159#1:3914\n2160#1:3917\n2161#1:3920\n2162#1:3923\n2163#1:3926\n2164#1:3929\n2165#1:3932\n2166#1:3935\n669#1:3706,3\n669#1:3710\n1115#1:3745,3\n1115#1:3749\n1126#1:3750,5\n1133#1:3755,5\n1723#1:3766,5\n2877#1:4051,5\n2879#1:4056,5\n3057#1:4077,3\n3057#1:4081\n3075#1:4108,3\n3075#1:4112\n949#1:3711,3\n949#1:3714,7\n949#1:3722,3\n949#1:3726,2\n949#1:3729,6\n949#1:3735\n2035#1:3794,3\n2035#1:3797,7\n2035#1:3805,3\n2035#1:3809,9\n2035#1:3818\n1095#1:3736\n1098#1:3737\n1112#1:3739,6\n1111#1:3738\n1116#1:3748\n1552#1:3760\n1587#1:3763\n1961#1:3790\n1961#1:3791,3\n2076#1:3819\n2268#1:3945\n2484#1:3946\n2076#1:3820,11\n2076#1:3831,3\n2076#1:3834,2\n2076#1:3886,2\n2076#1:3888,3\n2076#1:3891\n2076#1:3836\n2076#1:3837,12\n2076#1:3850,2\n2076#1:3855,8\n2076#1:3866,9\n2076#1:3878,8\n2076#1:3849\n2076#1:3852,3\n2076#1:3875,3\n2076#1:3863\n2076#1:3864,2\n2159#1:3912\n2160#1:3915\n2161#1:3918\n2162#1:3921\n2163#1:3924\n2164#1:3927\n2165#1:3930\n2166#1:3933\n2175#1:3936,5\n2510#1:3947,5\n2519#1:3952,5\n2522#1:3957,5\n2348#1:4113,5\n2349#1:4118,5\n2528#1:3962,4\n2528#1:3966,7\n2528#1:3974,3\n2528#1:3978,9\n2528#1:3987\n3068#1:4082,4\n3068#1:4086,7\n3068#1:4094,3\n3068#1:4098,9\n3068#1:4107\n2580#1:4034,4\n2580#1:4038,6\n2580#1:4045,3\n2580#1:4049,2\n2580#1:4061,6\n2580#1:4067\n2954#1:4075,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0098\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\r\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0014\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u000f\u0008\u0001\u0018\u0000 \u00ff\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\n\u00e0\u0001\u00ed\u0001\u00e9\u0001\u00d5\u0001\u00d9\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ5\u0010\u0015\u001a\u00020\u000f2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008!\u0010\"J/\u0010(\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010\'\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008(\u0010)J\'\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020+H\u0002\u00a2\u0006\u0004\u0008-\u0010.J\u001f\u0010/\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008/\u00100J\u001b\u00101\u001a\u00020\t*\u00020\u001a2\u0006\u0010\u001f\u001a\u00020+H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0015\u00105\u001a\u0004\u0018\u000104*\u000203H\u0002\u00a2\u0006\u0004\u00085\u00106J\u001f\u00107\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u00087\u00100J\u0017\u00108\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008:\u00109J=\u0010@\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u00112\n\u0008\u0002\u0010<\u001a\u0004\u0018\u00010\u00112\u0010\u0008\u0002\u0010?\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=H\u0002\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010D\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020BH\u0002\u00a2\u0006\u0004\u0008D\u0010EJ\u001f\u0010F\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011H\u0003\u00a2\u0006\u0004\u0008F\u0010GJ?\u0010M\u001a\u00020B2\u0006\u0010\u0019\u001a\u00020\u00112\u0008\u0010H\u001a\u0004\u0018\u00010\u00112\u0008\u0010I\u001a\u0004\u0018\u00010\u00112\u0008\u0010J\u001a\u0004\u0018\u00010\u00112\u0008\u0010L\u001a\u0004\u0018\u00010KH\u0002\u00a2\u0006\u0004\u0008M\u0010NJ\u0017\u0010O\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008O\u00109J)\u0010S\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\u00112\u0008\u0010R\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008S\u0010TJ\u0013\u0010U\u001a\u00020\u000f*\u00020+H\u0003\u00a2\u0006\u0004\u0008U\u0010VJ\u0013\u0010W\u001a\u00020\u000f*\u00020+H\u0002\u00a2\u0006\u0004\u0008W\u0010VJ#\u0010Z\u001a\u00020\u0013*\u00020+2\u0006\u0010X\u001a\u00020+2\u0006\u0010Y\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008Z\u0010[J#\u0010]\u001a\u00020\u0013*\u00020+2\u0006\u0010X\u001a\u00020+2\u0006\u0010\\\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008]\u0010[J1\u0010_\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020>2\u0008\u0010R\u001a\u0004\u0018\u00010QH\u0002\u00a2\u0006\u0004\u0008_\u0010`J\'\u0010e\u001a\u00020d2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010a\u001a\u00020 2\u0006\u0010c\u001a\u00020bH\u0002\u00a2\u0006\u0004\u0008e\u0010fJ\u001b\u0010g\u001a\u00020d*\u00020 2\u0006\u0010a\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008g\u0010hJ#\u0010l\u001a\u0004\u0018\u00010k2\u0008\u0010i\u001a\u0004\u0018\u00010+2\u0006\u0010j\u001a\u00020dH\u0002\u00a2\u0006\u0004\u0008l\u0010mJ#\u0010s\u001a\u00020r*\u00020b2\u0006\u0010o\u001a\u00020n2\u0006\u0010q\u001a\u00020pH\u0002\u00a2\u0006\u0004\u0008s\u0010tJ%\u0010w\u001a\u0004\u0018\u00010 *\u00020r2\u0006\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008w\u0010xJ\u0015\u0010z\u001a\u0004\u0018\u00010y*\u00020rH\u0002\u00a2\u0006\u0004\u0008z\u0010{J%\u0010}\u001a\u0004\u0018\u00010|*\u00020r2\u0006\u0010u\u001a\u00020#2\u0006\u0010v\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008}\u0010~J(\u0010\u007f\u001a\u00020 *\u00020d2\u0008\u0008\u0002\u0010u\u001a\u00020#2\u0008\u0008\u0002\u0010v\u001a\u00020#H\u0002\u00a2\u0006\u0005\u0008\u007f\u0010\u0080\u0001J\u001a\u0010\u0081\u0001\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u00a2\u0006\u0006\u0008\u0081\u0001\u0010\u0082\u0001J3\u0010\u0084\u0001\u001a\u0004\u0018\u00018\u0000\"\t\u0008\u0000\u0010\u0083\u0001*\u00020K2\u0008\u0010L\u001a\u0004\u0018\u00018\u00002\u0008\u0008\u0001\u0010o\u001a\u00020\u0011H\u0002\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0088\u0001\u001a\u00020\t2\u0008\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0002\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020\t2\u0008\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0002\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u0089\u0001J&\u0010\u008d\u0001\u001a\u00020\t2\u0008\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0008\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0002\u00a2\u0006\u0006\u0008\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\tH\u0002\u00a2\u0006\u0005\u0008\u008f\u0001\u0010\u000bJ\u0011\u0010\u0090\u0001\u001a\u00020\tH\u0002\u00a2\u0006\u0005\u0008\u0090\u0001\u0010\u000bJ!\u0010\u0092\u0001\u001a\u00020\t2\r\u0010\u0091\u0001\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000cH\u0002\u00a2\u0006\u0006\u0008\u0092\u0001\u0010\u0093\u0001J+\u0010\u0097\u0001\u001a\u00020\u000f2\u0007\u0010\u0094\u0001\u001a\u00020\u00112\u000e\u0010\u0096\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010=H\u0002\u00a2\u0006\u0006\u0008\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u009a\u0001\u001a\u00020\t2\u0008\u0010\u0099\u0001\u001a\u00030\u0095\u0001H\u0002\u00a2\u0006\u0006\u0008\u009a\u0001\u0010\u009b\u0001J.\u0010\u009e\u0001\u001a\u00020\t2\u0007\u0010\u009c\u0001\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u00112\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010>H\u0002\u00a2\u0006\u0006\u0008\u009e\u0001\u0010\u009f\u0001J%\u0010\u00a3\u0001\u001a\u00020\t2\u0007\u0010\u00a0\u0001\u001a\u00020+2\u0008\u0010\u00a2\u0001\u001a\u00030\u00a1\u0001H\u0002\u00a2\u0006\u0006\u0008\u00a3\u0001\u0010\u00a4\u0001J\u001b\u0010\u00a5\u0001\u001a\u00020\u00112\u0007\u0010\u0094\u0001\u001a\u00020\u0011H\u0002\u00a2\u0006\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001J5\u0010\u00aa\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010\u00a7\u0001\u001a\u00020\u00112\u0007\u0010\u00a8\u0001\u001a\u00020\u000f2\u0007\u0010\u00a9\u0001\u001a\u00020\u000fH\u0002\u00a2\u0006\u0006\u0008\u00aa\u0001\u0010\u00ab\u0001J\u001b\u0010\u00ac\u0001\u001a\u00020\t2\u0007\u0010\u009c\u0001\u001a\u00020\u0011H\u0002\u00a2\u0006\u0006\u0008\u00ac\u0001\u0010\u0082\u0001J5\u0010\u00b0\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010\u00ae\u0001\u001a\u00020\u00112\u0007\u0010\u00af\u0001\u001a\u00020\u000fH\u0002\u00a2\u0006\u0006\u0008\u00b0\u0001\u0010\u00b1\u0001J\u001a\u0010\u00b2\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002\u00a2\u0006\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001J\u001a\u0010\u00b4\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002\u00a2\u0006\u0006\u0008\u00b4\u0001\u0010\u00b3\u0001J\u0019\u0010\u00b5\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+H\u0002\u00a2\u0006\u0005\u0008\u00b5\u0001\u0010VJ(\u0010\u00b7\u0001\u001a\u0005\u0018\u00010\u00b6\u00012\u0008\u0010\u001f\u001a\u0004\u0018\u00010+2\u0007\u0010\u00a7\u0001\u001a\u00020\u0011H\u0002\u00a2\u0006\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001J\u001e\u0010\u00b9\u0001\u001a\u0004\u0018\u00010>2\u0008\u0010\u001f\u001a\u0004\u0018\u00010+H\u0002\u00a2\u0006\u0006\u0008\u00b9\u0001\u0010\u00ba\u0001J\u0019\u0010\u00bc\u0001\u001a\u0004\u0018\u000103*\u00030\u00bb\u0001H\u0002\u00a2\u0006\u0006\u0008\u00bc\u0001\u0010\u00bd\u0001J\u001b\u0010\u00bf\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030\u00be\u0001H\u0016\u00a2\u0006\u0006\u0008\u00bf\u0001\u0010\u00c0\u0001J\u001b\u0010\u00c1\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030\u00be\u0001H\u0016\u00a2\u0006\u0006\u0008\u00c1\u0001\u0010\u00c0\u0001J\u001b\u0010\u00c3\u0001\u001a\u00020\t2\u0007\u0010\u00c2\u0001\u001a\u00020\u000fH\u0016\u00a2\u0006\u0006\u0008\u00c3\u0001\u0010\u00c4\u0001J\u001b\u0010\u00c5\u0001\u001a\u00020\t2\u0007\u0010\u00c2\u0001\u001a\u00020\u000fH\u0016\u00a2\u0006\u0006\u0008\u00c5\u0001\u0010\u00c4\u0001J*\u0010\u00c6\u0001\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000\u00a2\u0006\u0006\u0008\u00c6\u0001\u0010\u00c7\u0001J\u001b\u0010\u00c9\u0001\u001a\u00020\u000f2\u0007\u0010C\u001a\u00030\u00c8\u0001H\u0000\u00a2\u0006\u0006\u0008\u00c9\u0001\u0010\u00ca\u0001J#\u0010\u00cb\u0001\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020#2\u0007\u0010\u008f\u0001\u001a\u00020#H\u0001\u00a2\u0006\u0006\u0008\u00cb\u0001\u0010\u00cc\u0001J\u001d\u0010\u00cf\u0001\u001a\u00030\u00ce\u00012\u0008\u0010\u00cd\u0001\u001a\u00030\u00be\u0001H\u0016\u00a2\u0006\u0006\u0008\u00cf\u0001\u0010\u00d0\u0001J\u0011\u0010\u00d1\u0001\u001a\u00020\tH\u0000\u00a2\u0006\u0005\u0008\u00d1\u0001\u0010\u000bJ\u0013\u0010\u00d2\u0001\u001a\u00020\tH\u0080@\u00a2\u0006\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001J\u001c\u0010\u00d4\u0001\u001a\u00020\t2\u0008\u0010\u0087\u0001\u001a\u00030\u0086\u0001H\u0000\u00a2\u0006\u0006\u0008\u00d4\u0001\u0010\u0089\u0001R\u001b\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u0010\n\u0006\u0008\u00d5\u0001\u0010\u00d6\u0001\u001a\u0006\u0008\u00d7\u0001\u0010\u00d8\u0001R0\u0010\u00de\u0001\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001f\n\u0006\u0008\u00d9\u0001\u0010\u00b2\u0001\u0012\u0005\u0008\u00dd\u0001\u0010\u000b\u001a\u0006\u0008\u00da\u0001\u0010\u00db\u0001\"\u0006\u0008\u00dc\u0001\u0010\u0082\u0001R=\u0010\u00e7\u0001\u001a\u000f\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u000f0\u00df\u00018\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001f\n\u0006\u0008\u00e0\u0001\u0010\u00e1\u0001\u0012\u0005\u0008\u00e6\u0001\u0010\u000b\u001a\u0006\u0008\u00e2\u0001\u0010\u00e3\u0001\"\u0006\u0008\u00e4\u0001\u0010\u00e5\u0001R\u0018\u0010\u00eb\u0001\u001a\u00030\u00e8\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e9\u0001\u0010\u00ea\u0001R1\u0010\u00f1\u0001\u001a\u00020\u000f2\u0007\u0010\u00ec\u0001\u001a\u00020\u000f8\u0000@@X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00ed\u0001\u0010\u00ee\u0001\u001a\u0005\u0008\u00ef\u0001\u0010\u0018\"\u0006\u0008\u00f0\u0001\u0010\u00c4\u0001R*\u0010\u00f8\u0001\u001a\u00030\u00f2\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00f3\u0001\u0010\u00f4\u0001\u001a\u0006\u0008\u00ee\u0001\u0010\u00f5\u0001\"\u0006\u0008\u00f6\u0001\u0010\u00f7\u0001R\"\u0010\u00fc\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u00f9\u0001\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00fa\u0001\u0010\u00fb\u0001R+\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001\u001a\u0006\u0008\u00ff\u0001\u0010\u0080\u0002\"\u0006\u0008\u0081\u0002\u0010\u0082\u0002R\u0018\u0010\u0087\u0002\u001a\u00030\u0084\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0085\u0002\u0010\u0086\u0002R\u001e\u0010\u008b\u0002\u001a\u00070\u0088\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0089\u0002\u0010\u008a\u0002R\u0019\u0010\u008d\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008c\u0002\u0010\u00b2\u0001R\u0019\u0010\u008f\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008e\u0002\u0010\u00b2\u0001R\u001b\u0010\u0092\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0090\u0002\u0010\u0091\u0002R\u001b\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0093\u0002\u0010\u0091\u0002R\u0019\u0010\u0096\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u0095\u0002\u0010\u00ee\u0001R\u001f\u0010\u009b\u0002\u001a\n\u0012\u0005\u0012\u00030\u0098\u00020\u0097\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u0099\u0002\u0010\u009a\u0002R\u001f\u0010\u009d\u0002\u001a\n\u0012\u0005\u0012\u00030\u0098\u00020\u0097\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u009c\u0002\u0010\u009a\u0002R\'\u0010\u00a1\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0\u009e\u00020\u009e\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u009f\u0002\u0010\u00a0\u0002R&\u0010\u00a3\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020K0\u00a2\u00020\u009e\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008_\u0010\u00a0\u0002R\u0018\u0010\u00a4\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008Z\u0010\u00b2\u0001R\u001a\u0010\u00a6\u0002\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008!\u0010\u00a5\u0002R\u001f\u0010\u00a9\u0002\u001a\n\u0012\u0005\u0012\u00030\u0086\u00010\u00a7\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00d2\u0001\u0010\u00a8\u0002R\u001e\u0010\u00ac\u0002\u001a\t\u0012\u0004\u0012\u00020\t0\u00aa\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c6\u0001\u0010\u00ab\u0002R\u0018\u0010\u00ad\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u0015\u0010\u00ee\u0001R\u001c\u0010\u00b0\u0002\u001a\u0005\u0018\u00010\u00ae\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u008f\u0001\u0010\u00af\u0002R%\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c8B@\u0002X\u0082\u000e\u00a2\u0006\u000f\n\u0005\u0008O\u0010\u00b1\u0002\u001a\u0006\u0008\u00b2\u0002\u0010\u00b3\u0002R\u0019\u0010\u00b5\u0002\u001a\u00030\u008b\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008F\u0010\u00b4\u0002R)\u0010\u00bb\u0002\u001a\u00030\u00b6\u00028\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0005\u0008\u001b\u0010\u00b7\u0002\u001a\u0006\u0008\u0083\u0001\u0010\u00b8\u0002\"\u0006\u0008\u00b9\u0002\u0010\u00ba\u0002R)\u0010\u00be\u0002\u001a\u00030\u00b6\u00028\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0005\u0008s\u0010\u00b7\u0002\u001a\u0006\u0008\u00bc\u0002\u0010\u00b8\u0002\"\u0006\u0008\u00bd\u0002\u0010\u00ba\u0002R\u001e\u0010\u00c2\u0002\u001a\u00020>8\u0000X\u0080D\u00a2\u0006\u000f\n\u0005\u0008M\u0010\u00bf\u0002\u001a\u0006\u0008\u00c0\u0002\u0010\u00c1\u0002R\u001f\u0010\u00c4\u0002\u001a\u00020>8\u0000X\u0080D\u00a2\u0006\u0010\n\u0006\u0008\u00c9\u0001\u0010\u00bf\u0002\u001a\u0006\u0008\u00c3\u0002\u0010\u00c1\u0002R\u0017\u0010\u00c7\u0002\u001a\u00030\u00c5\u00028\u0002X\u0082\u0004\u00a2\u0006\u0007\n\u0005\u0008\u001d\u0010\u00c6\u0002R!\u0010\u00c8\u0002\u001a\n\u0012\u0005\u0012\u00030\u00a1\u00010\u0097\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00ef\u0001\u0010\u009a\u0002R\u001a\u0010\u00ca\u0002\u001a\u00030\u00a1\u00018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b4\u0001\u0010\u00c9\u0002R\u0019\u0010\u00cb\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00b2\u0001\u0010\u00ee\u0001R\u0018\u0010\u00cd\u0002\u001a\u00030\u00b6\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00cc\u0002\u0010\u00b7\u0002R\u0018\u0010\u00d0\u0002\u001a\u00030\u00ce\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00c3\u0002\u0010\u00cf\u0002R\u001f\u0010\u00d2\u0002\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u00d1\u00028\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00da\u0001\u0010\u00fb\u0001R%\u0010\u00d3\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u0095\u0001\u0012\u0004\u0012\u00020\t0\u00df\u00018\u0002X\u0082\u0004\u00a2\u0006\u0008\n\u0006\u0008\u00e6\u0001\u0010\u00e1\u0001R\u001e\u0010\u00d5\u0002\u001a\t\u0012\u0005\u0012\u00030\u00f9\u00010=8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00cc\u0002\u0010\u00d4\u0002R\u0016\u0010\u00d7\u0002\u001a\u00020\u000f8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00d6\u0002\u0010\u0018R!\u0010\u00db\u0002\u001a\u0005\u0018\u00010\u0084\u00028BX\u0082\u0004\u00a2\u0006\u000f\u0012\u0005\u0008\u00da\u0002\u0010\u000b\u001a\u0006\u0008\u00d8\u0002\u0010\u00d9\u0002R\u001b\u0010\u00dd\u0002\u001a\u00020 *\u00020\u001a8BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00f4\u0001\u0010\u00dc\u0002R\u0016\u0010\u00df\u0002\u001a\u00020\u000f8@X\u0080\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00de\u0002\u0010\u0018\u00a8\u0006\u00e0\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/platform/q;",
        "Landroidx/core/view/a;",
        "Landroid/view/View$OnAttachStateChangeListener;",
        "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;",
        "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "view",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;)V",
        "",
        "v0",
        "()V",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/semantics/b0;",
        "currentSemanticsNodes",
        "",
        "vertical",
        "",
        "direction",
        "Lo0/g;",
        "position",
        "x",
        "(Landroidx/collection/q0;ZIJ)Z",
        "h0",
        "()Z",
        "virtualViewId",
        "Landroidx/core/view/accessibility/b0;",
        "B",
        "(I)Landroidx/core/view/accessibility/b0;",
        "F",
        "()Landroidx/core/view/accessibility/b0;",
        "node",
        "Landroid/graphics/Rect;",
        "u",
        "(Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "Z0",
        "(FFFF)Landroid/graphics/Rect;",
        "info",
        "Landroidx/compose/ui/semantics/z;",
        "semanticsNode",
        "q0",
        "(ILandroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V",
        "N0",
        "(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V",
        "R0",
        "(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V",
        "Landroidx/compose/ui/text/f;",
        "Landroid/text/SpannableString;",
        "e1",
        "(Landroidx/compose/ui/text/f;)Landroid/text/SpannableString;",
        "V0",
        "e0",
        "(I)Z",
        "u0",
        "eventType",
        "contentChangeType",
        "",
        "",
        "contentDescription",
        "E0",
        "(IILjava/lang/Integer;Ljava/util/List;)Z",
        "Landroid/view/accessibility/AccessibilityEvent;",
        "event",
        "D0",
        "(Landroid/view/accessibility/AccessibilityEvent;)Z",
        "A",
        "(II)Landroid/view/accessibility/AccessibilityEvent;",
        "fromIndex",
        "toIndex",
        "itemCount",
        "",
        "text",
        "D",
        "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;",
        "z",
        "action",
        "Landroid/os/Bundle;",
        "arguments",
        "o0",
        "(IILandroid/os/Bundle;)Z",
        "j0",
        "(Landroidx/compose/ui/semantics/z;)Z",
        "z0",
        "scrollableAncestor",
        "offset",
        "t",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J",
        "offsetAdjustment",
        "x0",
        "extraDataKey",
        "s",
        "(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V",
        "nodeBoundsInScreen",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Lo0/j;",
        "a0",
        "(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;",
        "a1",
        "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Lo0/j;",
        "textNode",
        "bounds",
        "Landroid/graphics/RectF;",
        "d1",
        "(Landroidx/compose/ui/semantics/z;Lo0/j;)Landroid/graphics/RectF;",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/graphics/y3;",
        "C",
        "(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;",
        "leftOffset",
        "topOffset",
        "W0",
        "(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;",
        "",
        "b1",
        "(Landroidx/compose/ui/graphics/y3;)[F",
        "Landroid/graphics/Region;",
        "c1",
        "(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Region;",
        "X0",
        "(Lo0/j;FF)Landroid/graphics/Rect;",
        "h1",
        "(I)V",
        "T",
        "g1",
        "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;",
        "Landroidx/compose/ui/node/l0;",
        "layoutNode",
        "l0",
        "(Landroidx/compose/ui/node/l0;)V",
        "K0",
        "Landroidx/collection/b2;",
        "subtreeChangedSemanticsNodesIds",
        "J0",
        "(Landroidx/compose/ui/node/l0;Landroidx/collection/b2;)V",
        "y",
        "i1",
        "newSemanticsNodes",
        "I0",
        "(Landroidx/collection/q0;)V",
        "id",
        "Landroidx/compose/ui/platform/r4;",
        "oldScrollObservationScopes",
        "t0",
        "(ILjava/util/List;)Z",
        "scrollObservationScope",
        "w0",
        "(Landroidx/compose/ui/platform/r4;)V",
        "semanticsNodeId",
        "title",
        "G0",
        "(IILjava/lang/String;)V",
        "newNode",
        "Landroidx/compose/ui/platform/s4;",
        "oldNode",
        "C0",
        "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V",
        "B0",
        "(I)I",
        "granularity",
        "forward",
        "extendSelection",
        "f1",
        "(Landroidx/compose/ui/semantics/z;IZZ)Z",
        "H0",
        "start",
        "end",
        "traversalMode",
        "M0",
        "(Landroidx/compose/ui/semantics/z;IIZ)Z",
        "I",
        "(Landroidx/compose/ui/semantics/z;)I",
        "H",
        "f0",
        "Landroidx/compose/ui/platform/b$f;",
        "V",
        "(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/b$f;",
        "U",
        "(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;",
        "Landroidx/compose/ui/semantics/s;",
        "b0",
        "(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;",
        "Landroid/view/View;",
        "onViewAttachedToWindow",
        "(Landroid/view/View;)V",
        "onViewDetachedFromWindow",
        "enabled",
        "onAccessibilityStateChanged",
        "(Z)V",
        "onTouchExplorationStateChanged",
        "w",
        "(ZIJ)Z",
        "Landroid/view/MotionEvent;",
        "E",
        "(Landroid/view/MotionEvent;)Z",
        "d0",
        "(FF)I",
        "host",
        "Landroidx/core/view/accessibility/g0;",
        "getAccessibilityNodeProvider",
        "(Landroid/view/View;)Landroidx/core/view/accessibility/g0;",
        "n0",
        "v",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "m0",
        "a",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "c0",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "b",
        "Q",
        "()I",
        "O0",
        "R",
        "hoveredVirtualViewId",
        "Lkotlin/Function1;",
        "c",
        "Lkotlin/jvm/functions/Function1;",
        "W",
        "()Lkotlin/jvm/functions/Function1;",
        "S0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "X",
        "onSendAccessibilityEvent",
        "Landroid/view/accessibility/AccessibilityManager;",
        "d",
        "Landroid/view/accessibility/AccessibilityManager;",
        "accessibilityManager",
        "value",
        "e",
        "Z",
        "G",
        "L0",
        "accessibilityForceEnabledForTesting",
        "",
        "f",
        "J",
        "()J",
        "U0",
        "(J)V",
        "SendRecurringAccessibilityEventsIntervalMillis",
        "Landroid/accessibilityservice/AccessibilityServiceInfo;",
        "g",
        "Ljava/util/List;",
        "_enabledServices",
        "h",
        "Ljava/lang/Boolean;",
        "Y",
        "()Ljava/lang/Boolean;",
        "T0",
        "(Ljava/lang/Boolean;)V",
        "requestFromAccessibilityToolForTesting",
        "Landroid/os/Handler;",
        "i",
        "Landroid/os/Handler;",
        "legacyMainHandler",
        "Landroidx/compose/ui/platform/q$d;",
        "j",
        "Landroidx/compose/ui/platform/q$d;",
        "nodeProvider",
        "k",
        "accessibilityFocusedVirtualViewId",
        "l",
        "focusedVirtualViewId",
        "m",
        "Landroidx/core/view/accessibility/b0;",
        "currentlyAccessibilityFocusedANI",
        "n",
        "currentlyFocusedANI",
        "o",
        "sendingFocusAffectingEvent",
        "Landroidx/collection/a2;",
        "Landroidx/compose/ui/semantics/p;",
        "p",
        "Landroidx/collection/a2;",
        "pendingHorizontalScrollEvents",
        "q",
        "pendingVerticalScrollEvents",
        "Landroidx/collection/q3;",
        "r",
        "Landroidx/collection/q3;",
        "actionIdToLabel",
        "Landroidx/collection/m2;",
        "labelToActionId",
        "accessibilityCursorPosition",
        "Ljava/lang/Integer;",
        "previousTraversedNode",
        "Landroidx/collection/d;",
        "Landroidx/collection/d;",
        "subtreeChangedLayoutNodes",
        "Lkotlinx/coroutines/channels/p;",
        "Lkotlinx/coroutines/channels/p;",
        "boundsUpdateChannel",
        "currentSemanticsNodesInvalidated",
        "Landroidx/compose/ui/platform/q$e;",
        "Landroidx/compose/ui/platform/q$e;",
        "pendingTextTraversedEvent",
        "Landroidx/collection/q0;",
        "K",
        "()Landroidx/collection/q0;",
        "Landroidx/collection/b2;",
        "paneDisplayed",
        "Landroidx/collection/x1;",
        "Landroidx/collection/x1;",
        "()Landroidx/collection/x1;",
        "Q0",
        "(Landroidx/collection/x1;)V",
        "idToBeforeMap",
        "S",
        "P0",
        "idToAfterMap",
        "Ljava/lang/String;",
        "N",
        "()Ljava/lang/String;",
        "ExtraDataTestTraversalBeforeVal",
        "M",
        "ExtraDataTestTraversalAfterVal",
        "Landroidx/compose/ui/text/platform/e0;",
        "Landroidx/compose/ui/text/platform/e0;",
        "urlSpanCache",
        "previousSemanticsNodes",
        "Landroidx/compose/ui/platform/s4;",
        "previousSemanticsRoot",
        "checkingForSemanticsChanges",
        "L",
        "drawingOrder",
        "Ljava/lang/Runnable;",
        "Ljava/lang/Runnable;",
        "semanticsChangeChecker",
        "",
        "scrollObservationScopes",
        "scheduleScrollEventIfNeededLambda",
        "()Ljava/util/List;",
        "enabledServices",
        "i0",
        "isTouchExplorationEnabled",
        "O",
        "()Landroid/os/Handler;",
        "P",
        "handler",
        "(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;",
        "boundsInScreen",
        "g0",
        "isEnabled",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidComposeViewAccessibilityDelegateCompat.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 IntList.kt\nandroidx/collection/IntList\n+ 13 IntList.kt\nandroidx/collection/IntListKt\n+ 14 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 15 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 16 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 17 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 18 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 19 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 20 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 21 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 22 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 23 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 24 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n+ 25 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 26 IntSet.kt\nandroidx/collection/IntSet\n+ 27 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 28 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,3654:1\n111#2,2:3655\n65#2:3694\n69#2:3697\n65#2:3700\n69#2:3703\n65#2:3771\n69#2:3774\n65#2:3776\n69#2:3779\n65#2:3900\n69#2:3903\n65#2:3906\n69#2:3909\n397#3,3:3657\n354#3,6:3660\n364#3,3:3667\n367#3,9:3671\n400#3:3680\n425#3:3709\n382#3,4:3988\n354#3,6:3992\n364#3,3:3999\n367#3,9:4003\n386#3:4012\n390#3,3:4013\n354#3,6:4016\n364#3,3:4023\n367#3,2:4027\n370#3,6:4068\n393#3:4074\n425#3:4080\n425#3:4111\n1399#4:3666\n1270#4:3670\n1399#4:3721\n1270#4:3725\n1399#4:3804\n1270#4:3808\n1399#4:3973\n1270#4:3977\n1399#4:3998\n1270#4:4002\n1399#4:4022\n1270#4:4026\n1399#4:4044\n1270#4:4048\n1399#4:4093\n1270#4:4097\n78#5,5:3681\n78#5,5:4029\n30#6:3686\n30#6:3690\n30#6:3782\n30#6:3786\n30#6:3892\n30#6:3896\n30#6:3941\n53#7,3:3687\n53#7,3:3691\n60#7:3695\n70#7:3698\n60#7:3701\n70#7:3704\n60#7:3761\n70#7:3764\n60#7:3772\n70#7:3775\n60#7:3777\n70#7:3780\n53#7,3:3783\n53#7,3:3787\n53#7,3:3893\n53#7,3:3897\n60#7:3901\n70#7:3904\n60#7:3907\n70#7:3910\n60#7:3913\n70#7:3916\n60#7:3919\n70#7:3922\n60#7:3925\n70#7:3928\n60#7:3931\n70#7:3934\n53#7,3:3942\n23#8:3696\n23#8:3699\n23#8:3702\n23#8:3705\n23#8:3762\n23#8:3765\n23#8:3773\n23#8:3778\n23#8:3781\n23#8:3902\n23#8:3905\n23#8:3908\n23#8:3911\n23#8:3914\n23#8:3917\n23#8:3920\n23#8:3923\n23#8:3926\n23#8:3929\n23#8:3932\n23#8:3935\n35#9,3:3706\n39#9:3710\n35#9,3:3745\n39#9:3749\n71#9,5:3750\n71#9,5:3755\n35#9,5:3766\n35#9,5:4051\n35#9,5:4056\n35#9,3:4077\n39#9:4081\n35#9,3:4108\n39#9:4112\n231#10,3:3711\n200#10,7:3714\n211#10,3:3722\n214#10,2:3726\n217#10,6:3729\n234#10:3735\n231#10,3:3794\n200#10,7:3797\n211#10,3:3805\n214#10,9:3809\n234#10:3818\n1#11:3728\n65#12:3736\n65#12:3737\n237#12,6:3739\n905#13:3738\n438#14:3748\n57#15:3760\n61#15:3763\n37#16:3790\n36#16,3:3791\n91#17:3819\n91#17:3945\n91#17:3946\n628#18,11:3820\n654#18,3:3831\n639#18,2:3834\n642#18,2:3886\n657#18,3:3888\n644#18:3891\n573#19:3836\n586#19,12:3837\n602#19,2:3850\n604#19,8:3855\n612#19,9:3866\n621#19,8:3878\n247#20:3849\n240#21,3:3852\n243#21,3:3875\n1107#22:3863\n1085#22,2:3864\n48#23:3912\n53#23:3915\n48#23:3918\n53#23:3921\n48#23:3924\n53#23:3927\n48#23:3930\n53#23:3933\n36#24,5:3936\n27#25,5:3947\n27#25,5:3952\n27#25,5:3957\n27#25,5:4113\n27#25,5:4118\n255#26,4:3962\n225#26,7:3966\n236#26,3:3974\n239#26,9:3978\n259#26:3987\n255#26,4:4082\n225#26,7:4086\n236#26,3:4094\n239#26,9:4098\n259#26:4107\n357#27,4:4034\n329#27,6:4038\n339#27,3:4045\n342#27,2:4049\n345#27,6:4061\n361#27:4067\n138#28,2:4075\n*S KotlinDebug\n*F\n+ 1 AndroidComposeViewAccessibilityDelegateCompat.android.kt\nandroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat\n*L\n469#1:3655,2\n606#1:3694\n607#1:3697\n608#1:3700\n609#1:3703\n1834#1:3771\n1834#1:3774\n1857#1:3776\n1858#1:3779\n2134#1:3900\n2135#1:3903\n2136#1:3906\n2137#1:3909\n478#1:3657,3\n478#1:3660,6\n478#1:3667,3\n478#1:3671,9\n478#1:3680\n670#1:3709\n2546#1:3988,4\n2546#1:3992,6\n2546#1:3999,3\n2546#1:4003,9\n2546#1:4012\n2569#1:4013,3\n2569#1:4016,6\n2569#1:4023,3\n2569#1:4027,2\n2569#1:4068,6\n2569#1:4074\n3058#1:4080\n3077#1:4111\n478#1:3666\n478#1:3670\n949#1:3721\n949#1:3725\n2035#1:3804\n2035#1:3808\n2528#1:3973\n2528#1:3977\n2546#1:3998\n2546#1:4002\n2569#1:4022\n2569#1:4026\n2580#1:4044\n2580#1:4048\n3068#1:4093\n3068#1:4097\n549#1:3681,5\n2574#1:4029,5\n600#1:3686\n601#1:3690\n1871#1:3782\n1906#1:3786\n2128#1:3892\n2130#1:3896\n2253#1:3941\n600#1:3687,3\n601#1:3691,3\n606#1:3695\n607#1:3698\n608#1:3701\n609#1:3704\n1552#1:3761\n1587#1:3764\n1834#1:3772\n1834#1:3775\n1857#1:3777\n1858#1:3780\n1871#1:3783,3\n1906#1:3787,3\n2128#1:3893,3\n2130#1:3897,3\n2134#1:3901\n2135#1:3904\n2136#1:3907\n2137#1:3910\n2159#1:3913\n2160#1:3916\n2161#1:3919\n2162#1:3922\n2163#1:3925\n2164#1:3928\n2165#1:3931\n2166#1:3934\n2253#1:3942,3\n606#1:3696\n607#1:3699\n608#1:3702\n609#1:3705\n1552#1:3762\n1587#1:3765\n1834#1:3773\n1857#1:3778\n1858#1:3781\n2134#1:3902\n2135#1:3905\n2136#1:3908\n2137#1:3911\n2159#1:3914\n2160#1:3917\n2161#1:3920\n2162#1:3923\n2163#1:3926\n2164#1:3929\n2165#1:3932\n2166#1:3935\n669#1:3706,3\n669#1:3710\n1115#1:3745,3\n1115#1:3749\n1126#1:3750,5\n1133#1:3755,5\n1723#1:3766,5\n2877#1:4051,5\n2879#1:4056,5\n3057#1:4077,3\n3057#1:4081\n3075#1:4108,3\n3075#1:4112\n949#1:3711,3\n949#1:3714,7\n949#1:3722,3\n949#1:3726,2\n949#1:3729,6\n949#1:3735\n2035#1:3794,3\n2035#1:3797,7\n2035#1:3805,3\n2035#1:3809,9\n2035#1:3818\n1095#1:3736\n1098#1:3737\n1112#1:3739,6\n1111#1:3738\n1116#1:3748\n1552#1:3760\n1587#1:3763\n1961#1:3790\n1961#1:3791,3\n2076#1:3819\n2268#1:3945\n2484#1:3946\n2076#1:3820,11\n2076#1:3831,3\n2076#1:3834,2\n2076#1:3886,2\n2076#1:3888,3\n2076#1:3891\n2076#1:3836\n2076#1:3837,12\n2076#1:3850,2\n2076#1:3855,8\n2076#1:3866,9\n2076#1:3878,8\n2076#1:3849\n2076#1:3852,3\n2076#1:3875,3\n2076#1:3863\n2076#1:3864,2\n2159#1:3912\n2160#1:3915\n2161#1:3918\n2162#1:3921\n2163#1:3924\n2164#1:3927\n2165#1:3930\n2166#1:3933\n2175#1:3936,5\n2510#1:3947,5\n2519#1:3952,5\n2522#1:3957,5\n2348#1:4113,5\n2349#1:4118,5\n2528#1:3962,4\n2528#1:3966,7\n2528#1:3974,3\n2528#1:3978,9\n2528#1:3987\n3068#1:4082,4\n3068#1:4086,7\n3068#1:4094,3\n3068#1:4098,9\n3068#1:4107\n2580#1:4034,4\n2580#1:4038,6\n2580#1:4045,3\n2580#1:4049,2\n2580#1:4061,6\n2580#1:4067\n2954#1:4075,2\n*E\n"
    }
.end annotation


# static fields
.field public static final A2:I = 0x0

.field public static final B2:I = 0x1

.field public static final C2:I = 0x2

.field public static final D2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final E2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final F2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final G2:I = 0x186a0

.field public static final H2:I = -0x1

.field public static final I2:I = 0x14

.field public static final J2:I = 0x2000

.field public static final K2:J = 0x3e8L

.field private static final L2:Landroidx/collection/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final Q1:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final Y:Landroidx/compose/ui/platform/q$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final Z:I = 0x8

.field public static final p0:I = -0x80000000

.field public static final p1:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final p2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final w2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final x2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final y2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final z2:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private A:Landroidx/collection/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private B:Landroidx/collection/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private C:Landroidx/collection/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final D:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final E:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final F:Landroidx/compose/ui/text/platform/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private G:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/platform/s4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private H:Landroidx/compose/ui/platform/s4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private I:Z

.field private final L:Landroidx/collection/x1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final M:Ljava/lang/Runnable;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final Q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/platform/r4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final X:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/platform/r4;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final a:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/accessibility/AccessibilityEvent;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroid/view/accessibility/AccessibilityManager;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:J

.field private g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Landroid/accessibilityservice/AccessibilityServiceInfo;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Ljava/lang/Boolean;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroid/os/Handler;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/compose/ui/platform/q$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:I

.field private l:I

.field private m:Landroidx/core/view/accessibility/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Landroidx/core/view/accessibility/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private o:Z

.field private final p:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/semantics/p;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/collection/a2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/a2<",
            "Landroidx/compose/ui/semantics/p;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Landroidx/collection/q3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q3<",
            "Landroidx/collection/q3<",
            "Ljava/lang/CharSequence;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Landroidx/collection/q3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q3<",
            "Landroidx/collection/m2<",
            "Ljava/lang/CharSequence;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private t:I

.field private u:Ljava/lang/Integer;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final v:Landroidx/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/d<",
            "Landroidx/compose/ui/node/l0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final w:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private x:Z

.field private y:Landroidx/compose/ui/platform/q$e;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Landroidx/collection/q0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 33

    .prologue
    const-string v0, "android.widget.EditText"

    sput-object v0, Landroidx/compose/ui/platform/q;->Q1:Ljava/lang/String;

    const-string v0, "android.view.View"

    sput-object v0, Landroidx/compose/ui/platform/q;->p1:Ljava/lang/String;

    const-string v0, "android.widget.TextView"

    sput-object v0, Landroidx/compose/ui/platform/q;->p2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.shapeType"

    sput-object v0, Landroidx/compose/ui/platform/q;->z2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.id"

    sput-object v0, Landroidx/compose/ui/platform/q;->y2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.testTag"

    sput-object v0, Landroidx/compose/ui/platform/q;->x2:Ljava/lang/String;

    const-string v0, "AccessibilityDelegate"

    sput-object v0, Landroidx/compose/ui/platform/q;->w2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.shapeRegion"

    sput-object v0, Landroidx/compose/ui/platform/q;->F2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.shapeCorners"

    sput-object v0, Landroidx/compose/ui/platform/q;->E2:Ljava/lang/String;

    const-string v0, "androidx.compose.ui.semantics.shapeRect"

    sput-object v0, Landroidx/compose/ui/platform/q;->D2:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/ui/platform/q$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/platform/q;->Y:Landroidx/compose/ui/platform/q$c;

    .line 8
    sget v1, Landroidx/compose/ui/i0$b;->a:I

    .line 10
    sget v2, Landroidx/compose/ui/i0$b;->b:I

    .line 12
    sget v3, Landroidx/compose/ui/i0$b;->m:I

    .line 14
    sget v4, Landroidx/compose/ui/i0$b;->x:I

    .line 16
    sget v5, Landroidx/compose/ui/i0$b;->A:I

    .line 18
    sget v6, Landroidx/compose/ui/i0$b;->B:I

    .line 20
    sget v7, Landroidx/compose/ui/i0$b;->C:I

    .line 22
    sget v8, Landroidx/compose/ui/i0$b;->D:I

    .line 24
    sget v9, Landroidx/compose/ui/i0$b;->E:I

    .line 26
    sget v10, Landroidx/compose/ui/i0$b;->F:I

    .line 28
    sget v11, Landroidx/compose/ui/i0$b;->c:I

    .line 30
    sget v12, Landroidx/compose/ui/i0$b;->d:I

    .line 32
    sget v13, Landroidx/compose/ui/i0$b;->e:I

    .line 34
    sget v14, Landroidx/compose/ui/i0$b;->f:I

    .line 36
    sget v15, Landroidx/compose/ui/i0$b;->g:I

    .line 38
    sget v16, Landroidx/compose/ui/i0$b;->h:I

    .line 40
    sget v17, Landroidx/compose/ui/i0$b;->i:I

    .line 42
    sget v18, Landroidx/compose/ui/i0$b;->j:I

    .line 44
    sget v19, Landroidx/compose/ui/i0$b;->k:I

    .line 46
    sget v20, Landroidx/compose/ui/i0$b;->l:I

    .line 48
    sget v21, Landroidx/compose/ui/i0$b;->n:I

    .line 50
    sget v22, Landroidx/compose/ui/i0$b;->o:I

    .line 52
    sget v23, Landroidx/compose/ui/i0$b;->p:I

    .line 54
    sget v24, Landroidx/compose/ui/i0$b;->q:I

    .line 56
    sget v25, Landroidx/compose/ui/i0$b;->r:I

    .line 58
    sget v26, Landroidx/compose/ui/i0$b;->s:I

    .line 60
    sget v27, Landroidx/compose/ui/i0$b;->t:I

    .line 62
    sget v28, Landroidx/compose/ui/i0$b;->u:I

    .line 64
    sget v29, Landroidx/compose/ui/i0$b;->v:I

    .line 66
    sget v30, Landroidx/compose/ui/i0$b;->w:I

    .line 68
    sget v31, Landroidx/compose/ui/i0$b;->y:I

    .line 70
    sget v32, Landroidx/compose/ui/i0$b;->z:I

    .line 72
    filled-new-array/range {v1 .. v32}, [I

    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Landroidx/collection/n0;->h([I)Landroidx/collection/m0;

    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Landroidx/compose/ui/platform/q;->L2:Landroidx/collection/m0;

    .line 82
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/core/view/a;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 6
    const/high16 v0, -0x80000000

    .line 8
    iput v0, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 10
    new-instance v1, Landroidx/compose/ui/platform/q$i;

    .line 12
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/q$i;-><init>(Landroidx/compose/ui/platform/q;)V

    .line 15
    iput-object v1, p0, Landroidx/compose/ui/platform/q;->c:Lkotlin/jvm/functions/Function1;

    .line 17
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    move-result-object v1

    .line 21
    const-string v2, "accessibility"

    .line 23
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    const-string v2, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    check-cast v1, Landroid/view/accessibility/AccessibilityManager;

    .line 34
    iput-object v1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 36
    const-wide/16 v1, 0x64

    .line 38
    iput-wide v1, p0, Landroidx/compose/ui/platform/q;->f:J

    .line 40
    new-instance v1, Landroid/os/Handler;

    .line 42
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 45
    move-result-object v2

    .line 46
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 49
    iput-object v1, p0, Landroidx/compose/ui/platform/q;->i:Landroid/os/Handler;

    .line 51
    new-instance v1, Landroidx/compose/ui/platform/q$d;

    .line 53
    invoke-direct {v1, p0}, Landroidx/compose/ui/platform/q$d;-><init>(Landroidx/compose/ui/platform/q;)V

    .line 56
    iput-object v1, p0, Landroidx/compose/ui/platform/q;->j:Landroidx/compose/ui/platform/q$d;

    .line 58
    iput v0, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 60
    iput v0, p0, Landroidx/compose/ui/platform/q;->l:I

    .line 62
    new-instance v0, Landroidx/collection/a2;

    .line 64
    const/4 v1, 0x0

    .line 65
    const/4 v2, 0x1

    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/a2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 70
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->p:Landroidx/collection/a2;

    .line 72
    new-instance v0, Landroidx/collection/a2;

    .line 74
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/a2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 77
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->q:Landroidx/collection/a2;

    .line 79
    new-instance v0, Landroidx/collection/q3;

    .line 81
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/q3;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 84
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->r:Landroidx/collection/q3;

    .line 86
    new-instance v0, Landroidx/collection/q3;

    .line 88
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/q3;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->s:Landroidx/collection/q3;

    .line 93
    const/4 v0, -0x1

    .line 94
    iput v0, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 96
    new-instance v0, Landroidx/collection/d;

    .line 98
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/d;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 101
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 103
    const/4 v0, 0x6

    .line 104
    invoke-static {v2, v3, v3, v0, v3}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 107
    move-result-object v0

    .line 108
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->w:Lkotlinx/coroutines/channels/p;

    .line 110
    iput-boolean v2, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 112
    invoke-static {}, Landroidx/collection/r0;->d()Landroidx/collection/q0;

    .line 115
    move-result-object v0

    .line 116
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->z:Landroidx/collection/q0;

    .line 118
    new-instance v0, Landroidx/collection/b2;

    .line 120
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 123
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->A:Landroidx/collection/b2;

    .line 125
    new-instance v0, Landroidx/collection/x1;

    .line 127
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/x1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 130
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    .line 132
    new-instance v0, Landroidx/collection/x1;

    .line 134
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/x1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 137
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    .line 139
    const-string v0, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"

    .line 141
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->D:Ljava/lang/String;

    .line 143
    const-string v0, "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"

    .line 145
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->E:Ljava/lang/String;

    .line 147
    new-instance v0, Landroidx/compose/ui/text/platform/e0;

    .line 149
    invoke-direct {v0}, Landroidx/compose/ui/text/platform/e0;-><init>()V

    .line 152
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->F:Landroidx/compose/ui/text/platform/e0;

    .line 154
    invoke-static {}, Landroidx/collection/r0;->j()Landroidx/collection/a2;

    .line 157
    move-result-object v0

    .line 158
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 160
    new-instance v0, Landroidx/compose/ui/platform/s4;

    .line 162
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 165
    move-result-object v1

    .line 166
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 169
    move-result-object v1

    .line 170
    invoke-static {}, Landroidx/collection/r0;->d()Landroidx/collection/q0;

    .line 173
    move-result-object v2

    .line 174
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 177
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->H:Landroidx/compose/ui/platform/s4;

    .line 179
    invoke-static {}, Landroidx/collection/i0;->j()Landroidx/collection/x1;

    .line 182
    move-result-object v0

    .line 183
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->L:Landroidx/collection/x1;

    .line 185
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 188
    new-instance p1, Landroidx/compose/ui/platform/p;

    .line 190
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/p;-><init>(Landroidx/compose/ui/platform/q;)V

    .line 193
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->M:Ljava/lang/Runnable;

    .line 195
    new-instance p1, Ljava/util/ArrayList;

    .line 197
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 200
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 202
    new-instance p1, Landroidx/compose/ui/platform/q$k;

    .line 204
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/q$k;-><init>(Landroidx/compose/ui/platform/q;)V

    .line 207
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->X:Lkotlin/jvm/functions/Function1;

    .line 209
    return-void
.end method

.method private final A(II)Landroid/view/accessibility/AccessibilityEvent;
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    .line 4
    move-result-object p2

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setEnabled(Z)V

    .line 9
    const-string v0, "android.view.View"

    .line 11
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 29
    invoke-virtual {p2, v0, p1}, Landroid/view/accessibility/AccessibilityRecord;->setSource(Landroid/view/View;I)V

    .line 32
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroidx/compose/ui/semantics/b0;

    .line 48
    if-eqz p1, :cond_0

    .line 50
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 60
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 67
    move-result v0

    .line 68
    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityRecord;->setPassword(Z)V

    .line 71
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->y()Landroidx/compose/ui/semantics/j0;

    .line 82
    move-result-object v0

    .line 83
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 86
    move-result-object p1

    .line 87
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 89
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    move-result p1

    .line 93
    invoke-static {p2, p1}, Landroidx/core/view/accessibility/b;->i(Landroid/view/accessibility/AccessibilityEvent;Z)V

    .line 96
    :cond_0
    return-object p2
.end method

.method private static final A0(Landroidx/compose/ui/platform/q;)V
    .locals 4

    .prologue
    .line 1
    const-string v0, "measureAndLayout"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 8
    const/4 v1, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/node/z1;->j(Landroidx/compose/ui/node/z1;ZILjava/lang/Object;)V

    .line 14
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 19
    const-string v0, "checkForSemanticsChanges"

    .line 21
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 24
    :try_start_1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->y()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 30
    iput-boolean v3, p0, Landroidx/compose/ui/platform/q;->I:Z

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p0

    .line 34
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 37
    throw p0

    .line 38
    :catchall_1
    move-exception p0

    .line 39
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 42
    throw p0
.end method

.method private final B(I)Landroidx/core/view/accessibility/b0;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->M1()Landroidx/compose/ui/platform/l1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/platform/l1;->p()Landroidx/lifecycle/o0;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Landroidx/lifecycle/d0$b;->DESTROYED:Landroidx/lifecycle/d0$b;

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->F()Landroidx/core/view/accessibility/b0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroidx/compose/ui/semantics/b0;

    .line 38
    if-nez v0, :cond_1

    .line 40
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->F()Landroidx/core/view/accessibility/b0;

    .line 43
    move-result-object p1

    .line 44
    return-object p1

    .line 45
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 52
    move-result-object v2

    .line 53
    sget-object v3, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 55
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/f0;->y()Landroidx/compose/ui/semantics/j0;

    .line 58
    move-result-object v3

    .line 59
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 62
    move-result-object v2

    .line 63
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    move-result v2

    .line 69
    const/4 v3, 0x0

    .line 70
    if-eqz v2, :cond_2

    .line 72
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->h0()Z

    .line 75
    move-result v4

    .line 76
    if-nez v4, :cond_2

    .line 78
    return-object v3

    .line 79
    :cond_2
    invoke-static {}, Landroidx/core/view/accessibility/b0;->O0()Landroidx/core/view/accessibility/b0;

    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v4, v2}, Landroidx/core/view/accessibility/b0;->a1(Z)V

    .line 86
    const/4 v2, -0x1

    .line 87
    if-ne p1, v2, :cond_4

    .line 89
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 91
    invoke-virtual {v2}, Landroid/view/View;->getParentForAccessibility()Landroid/view/ViewParent;

    .line 94
    move-result-object v2

    .line 95
    instance-of v5, v2, Landroid/view/View;

    .line 97
    if-eqz v5, :cond_3

    .line 99
    move-object v3, v2

    .line 100
    check-cast v3, Landroid/view/View;

    .line 102
    :cond_3
    invoke-virtual {v4, v3}, Landroidx/core/view/accessibility/b0;->R1(Landroid/view/View;)V

    .line 105
    goto :goto_1

    .line 106
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 109
    move-result-object v5

    .line 110
    if-eqz v5, :cond_5

    .line 112
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->s()I

    .line 115
    move-result v3

    .line 116
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v3

    .line 120
    :cond_5
    if-eqz v3, :cond_7

    .line 122
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 125
    move-result v3

    .line 126
    iget-object v5, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 128
    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->s()I

    .line 139
    move-result v5

    .line 140
    if-ne v3, v5, :cond_6

    .line 142
    goto :goto_0

    .line 143
    :cond_6
    move v2, v3

    .line 144
    :goto_0
    iget-object v3, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 146
    invoke-virtual {v4, v3, v2}, Landroidx/core/view/accessibility/b0;->S1(Landroid/view/View;I)V

    .line 149
    :goto_1
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 151
    invoke-virtual {v4, v2, p1}, Landroidx/core/view/accessibility/b0;->d2(Landroid/view/View;I)V

    .line 154
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/q;->u(Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;

    .line 157
    move-result-object v0

    .line 158
    invoke-virtual {v4, v0}, Landroidx/core/view/accessibility/b0;->f1(Landroid/graphics/Rect;)V

    .line 161
    invoke-direct {p0, p1, v4, v1}, Landroidx/compose/ui/platform/q;->q0(ILandroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V

    .line 164
    return-object v4

    .line 165
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 167
    const-string v1, "semanticsNode "

    .line 169
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 175
    const-string p1, " has null parent"

    .line 177
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 183
    move-result-object p1

    .line 184
    invoke-static {p1}, Lu0/a;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 187
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 189
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 192
    throw p1
.end method

.method private final B0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->s()I

    .line 14
    move-result v0

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    const/4 p1, -0x1

    .line 18
    :cond_0
    return p1
.end method

.method private final C(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->a()Landroidx/compose/ui/unit/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1, p2, p3, p4, v0}, Landroidx/compose/ui/graphics/j5;->a(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private final C0(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 10
    move-result-object v2

    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Ljava/util/Collection;

    .line 14
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    move v5, v4

    .line 20
    :goto_0
    if-ge v5, v3, :cond_2

    .line 22
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v6

    .line 26
    check-cast v6, Landroidx/compose/ui/semantics/z;

    .line 28
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 31
    move-result-object v7

    .line 32
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/z;->s()I

    .line 35
    move-result v8

    .line 36
    invoke-virtual {v7, v8}, Landroidx/collection/q0;->e(I)Z

    .line 39
    move-result v7

    .line 40
    if-eqz v7, :cond_1

    .line 42
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/platform/s4;->a()Landroidx/collection/b2;

    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/z;->s()I

    .line 49
    move-result v8

    .line 50
    invoke-virtual {v7, v8}, Landroidx/collection/s0;->d(I)Z

    .line 53
    move-result v7

    .line 54
    if-nez v7, :cond_0

    .line 56
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 59
    move-result-object v1

    .line 60
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->l0(Landroidx/compose/ui/node/l0;)V

    .line 63
    return-void

    .line 64
    :cond_0
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/z;->s()I

    .line 67
    move-result v6

    .line 68
    invoke-virtual {v1, v6}, Landroidx/collection/b2;->G(I)Z

    .line 71
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/platform/s4;->a()Landroidx/collection/b2;

    .line 77
    move-result-object v2

    .line 78
    iget-object v3, v2, Landroidx/collection/s0;->b:[I

    .line 80
    iget-object v2, v2, Landroidx/collection/s0;->a:[J

    .line 82
    array-length v5, v2

    .line 83
    add-int/lit8 v5, v5, -0x2

    .line 85
    if-ltz v5, :cond_6

    .line 87
    move v6, v4

    .line 88
    :goto_1
    aget-wide v7, v2, v6

    .line 90
    not-long v9, v7

    .line 91
    const/4 v11, 0x7

    .line 92
    shl-long/2addr v9, v11

    .line 93
    and-long/2addr v9, v7

    .line 94
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 99
    and-long/2addr v9, v11

    .line 100
    cmp-long v9, v9, v11

    .line 102
    if-eqz v9, :cond_5

    .line 104
    sub-int v9, v6, v5

    .line 106
    not-int v9, v9

    .line 107
    ushr-int/lit8 v9, v9, 0x1f

    .line 109
    const/16 v10, 0x8

    .line 111
    rsub-int/lit8 v9, v9, 0x8

    .line 113
    move v11, v4

    .line 114
    :goto_2
    if-ge v11, v9, :cond_4

    .line 116
    const-wide/16 v12, 0xff

    .line 118
    and-long/2addr v12, v7

    .line 119
    const-wide/16 v14, 0x80

    .line 121
    cmp-long v12, v12, v14

    .line 123
    if-gez v12, :cond_3

    .line 125
    shl-int/lit8 v12, v6, 0x3

    .line 127
    add-int/2addr v12, v11

    .line 128
    aget v12, v3, v12

    .line 130
    invoke-virtual {v1, v12}, Landroidx/collection/s0;->d(I)Z

    .line 133
    move-result v12

    .line 134
    if-nez v12, :cond_3

    .line 136
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 139
    move-result-object v1

    .line 140
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->l0(Landroidx/compose/ui/node/l0;)V

    .line 143
    return-void

    .line 144
    :cond_3
    shr-long/2addr v7, v10

    .line 145
    add-int/lit8 v11, v11, 0x1

    .line 147
    goto :goto_2

    .line 148
    :cond_4
    if-ne v9, v10, :cond_6

    .line 150
    :cond_5
    if-eq v6, v5, :cond_6

    .line 152
    add-int/lit8 v6, v6, 0x1

    .line 154
    goto :goto_1

    .line 155
    :cond_6
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 158
    move-result-object v1

    .line 159
    move-object v2, v1

    .line 160
    check-cast v2, Ljava/util/Collection;

    .line 162
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 165
    move-result v2

    .line 166
    :goto_3
    if-ge v4, v2, :cond_8

    .line 168
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 171
    move-result-object v3

    .line 172
    check-cast v3, Landroidx/compose/ui/semantics/z;

    .line 174
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 176
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->s()I

    .line 179
    move-result v6

    .line 180
    invoke-virtual {v5, v6}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 183
    move-result-object v5

    .line 184
    check-cast v5, Landroidx/compose/ui/platform/s4;

    .line 186
    if-eqz v5, :cond_7

    .line 188
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 191
    move-result-object v6

    .line 192
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->s()I

    .line 195
    move-result v7

    .line 196
    invoke-virtual {v6, v7}, Landroidx/collection/q0;->e(I)Z

    .line 199
    move-result v6

    .line 200
    if-eqz v6, :cond_7

    .line 202
    invoke-direct {v0, v3, v5}, Landroidx/compose/ui/platform/q;->C0(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V

    .line 205
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 207
    goto :goto_3

    .line 208
    :cond_8
    return-void
.end method

.method private final D(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x2000

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 6
    move-result-object p1

    .line 7
    if-eqz p2, :cond_0

    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result p2

    .line 13
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 16
    :cond_0
    if-eqz p3, :cond_1

    .line 18
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 27
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 30
    move-result p2

    .line 31
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 34
    :cond_2
    if-eqz p5, :cond_3

    .line 36
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 39
    move-result-object p2

    .line 40
    invoke-interface {p2, p5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    :cond_3
    return-object p1
.end method

.method private final D0(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 12
    move-result v0

    .line 13
    const/16 v2, 0x800

    .line 15
    if-eq v0, v2, :cond_1

    .line 17
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 20
    move-result v0

    .line 21
    const v2, 0x8000

    .line 24
    if-ne v0, v2, :cond_2

    .line 26
    :cond_1
    const/4 v0, 0x1

    .line 27
    iput-boolean v0, p0, Landroidx/compose/ui/platform/q;->o:Z

    .line 29
    :cond_2
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->c:Lkotlin/jvm/functions/Function1;

    .line 31
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/Boolean;

    .line 37
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    iput-boolean v1, p0, Landroidx/compose/ui/platform/q;->o:Z

    .line 43
    return p1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    iput-boolean v1, p0, Landroidx/compose/ui/platform/q;->o:Z

    .line 47
    throw p1
.end method

.method private final E0(IILjava/lang/Integer;Ljava/util/List;)Z
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    if-eq p1, v0, :cond_3

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p3, :cond_1

    .line 18
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 25
    :cond_1
    if-eqz p4, :cond_2

    .line 27
    const/16 v7, 0x3e

    .line 29
    const/4 v8, 0x0

    .line 30
    const-string v1, ","

    .line 32
    const/4 v2, 0x0

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    move-object v0, p4

    .line 38
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 45
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 48
    move-result p1

    .line 49
    return p1

    .line 50
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 51
    return p1
.end method

.method private final F()Landroidx/core/view/accessibility/b0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 3
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {}, Landroidx/core/view/accessibility/b0;->O0()Landroidx/core/view/accessibility/b0;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method static synthetic F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x4

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x8

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move-object p4, v0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/q;->E0(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method private final G0(IILjava/lang/String;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x20

    .line 7
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, Landroid/view/accessibility/AccessibilityEvent;->setContentChangeTypes(I)V

    .line 14
    if-eqz p3, :cond_0

    .line 16
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 19
    move-result-object p2

    .line 20
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 26
    return-void
.end method

.method private final H(Landroidx/compose/ui/semantics/z;)I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 48
    move-result-wide v0

    .line 49
    const-wide v2, 0xffffffffL

    .line 54
    and-long/2addr v0, v2

    .line 55
    long-to-int p1, v0

    .line 56
    return p1

    .line 57
    :cond_0
    iget p1, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 59
    return p1
.end method

.method private final H0(I)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->y:Landroidx/compose/ui/platform/q$e;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->d()Landroidx/compose/ui/semantics/z;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 12
    move-result v1

    .line 13
    if-eq p1, v1, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->f()J

    .line 23
    move-result-wide v3

    .line 24
    sub-long/2addr v1, v3

    .line 25
    const-wide/16 v3, 0x3e8

    .line 27
    cmp-long p1, v1, v3

    .line 29
    if-gtz p1, :cond_1

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->d()Landroidx/compose/ui/semantics/z;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 38
    move-result p1

    .line 39
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 42
    move-result p1

    .line 43
    const/high16 v1, 0x20000

    .line 45
    invoke-direct {p0, p1, v1}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->b()I

    .line 52
    move-result v1

    .line 53
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 56
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->e()I

    .line 59
    move-result v1

    .line 60
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 63
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->a()I

    .line 66
    move-result v1

    .line 67
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityEvent;->setAction(I)V

    .line 70
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->c()I

    .line 73
    move-result v1

    .line 74
    invoke-virtual {p1, v1}, Landroid/view/accessibility/AccessibilityEvent;->setMovementGranularity(I)V

    .line 77
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$e;->d()Landroidx/compose/ui/semantics/z;

    .line 84
    move-result-object v0

    .line 85
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 92
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 95
    :cond_1
    const/4 p1, 0x0

    .line 96
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->y:Landroidx/compose/ui/platform/q$e;

    .line 98
    return-void
.end method

.method private final I(Landroidx/compose/ui/semantics/z;)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 45
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 48
    move-result-wide v0

    .line 49
    const/16 p1, 0x20

    .line 51
    shr-long/2addr v0, p1

    .line 52
    long-to-int p1, v0

    .line 53
    return p1

    .line 54
    :cond_0
    iget p1, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 56
    return p1
.end method

.method private final I0(Landroidx/collection/q0;)V
    .locals 52
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v7, p1

    .line 5
    new-instance v8, Ljava/util/ArrayList;

    .line 7
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 9
    check-cast v1, Ljava/util/Collection;

    .line 11
    invoke-direct {v8, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 14
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 16
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 19
    iget-object v9, v7, Landroidx/collection/q0;->b:[I

    .line 21
    iget-object v10, v7, Landroidx/collection/q0;->a:[J

    .line 23
    array-length v1, v10

    .line 24
    const/4 v11, 0x2

    .line 25
    add-int/lit8 v12, v1, -0x2

    .line 27
    if-ltz v12, :cond_3d

    .line 29
    const/4 v14, 0x0

    .line 30
    :goto_0
    aget-wide v1, v10, v14

    .line 32
    not-long v3, v1

    .line 33
    const/4 v15, 0x7

    .line 34
    shl-long/2addr v3, v15

    .line 35
    and-long/2addr v3, v1

    .line 36
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 41
    and-long v3, v3, v16

    .line 43
    cmp-long v3, v3, v16

    .line 45
    if-eqz v3, :cond_3c

    .line 47
    sub-int v3, v14, v12

    .line 49
    not-int v3, v3

    .line 50
    ushr-int/lit8 v3, v3, 0x1f

    .line 52
    const/16 v4, 0x8

    .line 54
    rsub-int/lit8 v3, v3, 0x8

    .line 56
    move-wide/from16 v18, v1

    .line 58
    const/4 v1, 0x0

    .line 59
    :goto_1
    if-ge v1, v3, :cond_3b

    .line 61
    const-wide/16 v20, 0xff

    .line 63
    and-long v5, v18, v20

    .line 65
    const-wide/16 v22, 0x80

    .line 67
    cmp-long v2, v5, v22

    .line 69
    if-gez v2, :cond_3a

    .line 71
    shl-int/lit8 v2, v14, 0x3

    .line 73
    add-int/2addr v2, v1

    .line 74
    aget v2, v9, v2

    .line 76
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 78
    invoke-virtual {v5, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 81
    move-result-object v5

    .line 82
    move-object/from16 v24, v5

    .line 84
    check-cast v24, Landroidx/compose/ui/platform/s4;

    .line 86
    if-nez v24, :cond_0

    .line 88
    move/from16 v37, v1

    .line 90
    move/from16 v41, v3

    .line 92
    move-object/from16 v40, v8

    .line 94
    move-object/from16 v32, v9

    .line 96
    move-object/from16 v45, v10

    .line 98
    move/from16 v26, v11

    .line 100
    move/from16 v28, v15

    .line 102
    const/16 v27, 0x0

    .line 104
    goto/16 :goto_22

    .line 106
    :cond_0
    invoke-virtual {v7, v2}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 109
    move-result-object v5

    .line 110
    check-cast v5, Landroidx/compose/ui/semantics/b0;

    .line 112
    const/16 v25, 0x0

    .line 114
    if-eqz v5, :cond_1

    .line 116
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 119
    move-result-object v5

    .line 120
    goto :goto_2

    .line 121
    :cond_1
    move-object/from16 v5, v25

    .line 123
    :goto_2
    if-eqz v5, :cond_39

    .line 125
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 128
    move-result-object v6

    .line 129
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/s;->q()Landroidx/collection/r2;

    .line 132
    move-result-object v6

    .line 133
    move/from16 v26, v11

    .line 135
    iget-object v11, v6, Landroidx/collection/h3;->b:[Ljava/lang/Object;

    .line 137
    const/16 v27, 0x0

    .line 139
    iget-object v13, v6, Landroidx/collection/h3;->c:[Ljava/lang/Object;

    .line 141
    iget-object v6, v6, Landroidx/collection/h3;->a:[J

    .line 143
    move/from16 v28, v15

    .line 145
    array-length v15, v6

    .line 146
    add-int/lit8 v15, v15, -0x2

    .line 148
    if-ltz v15, :cond_35

    .line 150
    move/from16 v31, v4

    .line 152
    move-object/from16 v29, v5

    .line 154
    move/from16 v30, v27

    .line 156
    move/from16 v32, v30

    .line 158
    :goto_3
    aget-wide v4, v6, v32

    .line 160
    move-object/from16 v33, v6

    .line 162
    not-long v6, v4

    .line 163
    shl-long v6, v6, v28

    .line 165
    and-long/2addr v6, v4

    .line 166
    and-long v6, v6, v16

    .line 168
    cmp-long v6, v6, v16

    .line 170
    if-eqz v6, :cond_34

    .line 172
    sub-int v6, v32, v15

    .line 174
    not-int v6, v6

    .line 175
    ushr-int/lit8 v6, v6, 0x1f

    .line 177
    rsub-int/lit8 v7, v6, 0x8

    .line 179
    move-wide/from16 v34, v4

    .line 181
    move/from16 v4, v27

    .line 183
    :goto_4
    if-ge v4, v7, :cond_33

    .line 185
    and-long v5, v34, v20

    .line 187
    cmp-long v5, v5, v22

    .line 189
    if-gez v5, :cond_32

    .line 191
    shl-int/lit8 v5, v32, 0x3

    .line 193
    add-int/2addr v5, v4

    .line 194
    aget-object v6, v11, v5

    .line 196
    aget-object v5, v13, v5

    .line 198
    check-cast v6, Landroidx/compose/ui/semantics/j0;

    .line 200
    sget-object v36, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 202
    move/from16 v37, v1

    .line 204
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 207
    move-result-object v1

    .line 208
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 211
    move-result v1

    .line 212
    if-nez v1, :cond_3

    .line 214
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 217
    move-result-object v1

    .line 218
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_2

    .line 224
    goto :goto_5

    .line 225
    :cond_2
    move/from16 v1, v27

    .line 227
    goto :goto_6

    .line 228
    :cond_3
    :goto_5
    invoke-direct {v0, v2, v8}, Landroidx/compose/ui/platform/q;->t0(ILjava/util/List;)Z

    .line 231
    move-result v1

    .line 232
    :goto_6
    if-nez v1, :cond_4

    .line 234
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 237
    move-result-object v1

    .line 238
    invoke-static {v1, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 241
    move-result-object v1

    .line 242
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 245
    move-result v1

    .line 246
    if-eqz v1, :cond_4

    .line 248
    :goto_7
    move/from16 v39, v32

    .line 250
    move-object/from16 v32, v9

    .line 252
    move/from16 v9, v39

    .line 254
    goto/16 :goto_1f

    .line 256
    :cond_4
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 259
    move-result-object v1

    .line 260
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 263
    move-result v1

    .line 264
    if-eqz v1, :cond_6

    .line 266
    const-string v1, "null cannot be cast to non-null type kotlin.String"

    .line 268
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    check-cast v5, Ljava/lang/String;

    .line 273
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 276
    move-result-object v1

    .line 277
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 280
    move-result-object v6

    .line 281
    invoke-virtual {v1, v6}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 284
    move-result v1

    .line 285
    if-eqz v1, :cond_5

    .line 287
    move/from16 v1, v31

    .line 289
    invoke-direct {v0, v2, v1, v5}, Landroidx/compose/ui/platform/q;->G0(IILjava/lang/String;)V

    .line 292
    goto :goto_8

    .line 293
    :cond_5
    move/from16 v1, v31

    .line 295
    :goto_8
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 297
    goto :goto_7

    .line 298
    :cond_6
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->L()Landroidx/compose/ui/semantics/j0;

    .line 301
    move-result-object v1

    .line 302
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 305
    move-result v1

    .line 306
    const/16 v38, 0x40

    .line 308
    if-eqz v1, :cond_7

    .line 310
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 313
    move-result v1

    .line 314
    move v5, v3

    .line 315
    invoke-static/range {v38 .. v38}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 318
    move-result-object v3

    .line 319
    move v6, v5

    .line 320
    const/16 v5, 0x8

    .line 322
    move/from16 v36, v6

    .line 324
    const/4 v6, 0x0

    .line 325
    move/from16 v38, v2

    .line 327
    const/16 v2, 0x800

    .line 329
    move/from16 v39, v4

    .line 331
    const/4 v4, 0x0

    .line 332
    move/from16 v40, v32

    .line 334
    move-object/from16 v32, v9

    .line 336
    move/from16 v9, v40

    .line 338
    move-object/from16 v40, v8

    .line 340
    move/from16 v41, v36

    .line 342
    move/from16 v8, v38

    .line 344
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 347
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 350
    move-result v1

    .line 351
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 354
    move-result-object v3

    .line 355
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 358
    :goto_9
    move-object/from16 v45, v10

    .line 360
    goto/16 :goto_1e

    .line 362
    :cond_7
    move/from16 v39, v32

    .line 364
    move-object/from16 v32, v9

    .line 366
    move/from16 v9, v39

    .line 368
    move/from16 v41, v3

    .line 370
    move/from16 v39, v4

    .line 372
    move-object/from16 v40, v8

    .line 374
    move v8, v2

    .line 375
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    .line 378
    move-result-object v1

    .line 379
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 382
    move-result v1

    .line 383
    if-eqz v1, :cond_8

    .line 385
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 388
    move-result v1

    .line 389
    const/16 v2, 0x2000

    .line 391
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 394
    move-result-object v3

    .line 395
    const/16 v5, 0x8

    .line 397
    const/4 v6, 0x0

    .line 398
    const/16 v2, 0x800

    .line 400
    const/4 v4, 0x0

    .line 401
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 404
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 407
    move-result v1

    .line 408
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 411
    move-result-object v3

    .line 412
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 415
    goto :goto_9

    .line 416
    :cond_8
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->h()Landroidx/compose/ui/semantics/j0;

    .line 419
    move-result-object v1

    .line 420
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 423
    move-result v1

    .line 424
    if-eqz v1, :cond_9

    .line 426
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 429
    move-result v1

    .line 430
    const/16 v2, 0xc00

    .line 432
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 435
    move-result-object v3

    .line 436
    const/16 v5, 0x8

    .line 438
    const/4 v6, 0x0

    .line 439
    const/16 v2, 0x800

    .line 441
    const/4 v4, 0x0

    .line 442
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 445
    goto :goto_9

    .line 446
    :cond_9
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->G()Landroidx/compose/ui/semantics/j0;

    .line 449
    move-result-object v1

    .line 450
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 453
    move-result v1

    .line 454
    if-eqz v1, :cond_a

    .line 456
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 459
    move-result v1

    .line 460
    invoke-static/range {v38 .. v38}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 463
    move-result-object v3

    .line 464
    const/16 v5, 0x8

    .line 466
    const/4 v6, 0x0

    .line 467
    const/16 v2, 0x800

    .line 469
    const/4 v4, 0x0

    .line 470
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 473
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 476
    move-result v1

    .line 477
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 480
    move-result-object v3

    .line 481
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 484
    goto :goto_9

    .line 485
    :cond_a
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    .line 488
    move-result-object v1

    .line 489
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 492
    move-result v1

    .line 493
    const/4 v2, 0x4

    .line 494
    if-eqz v1, :cond_13

    .line 496
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 499
    move-result-object v1

    .line 500
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    .line 503
    move-result-object v4

    .line 504
    invoke-static {v1, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 507
    move-result-object v1

    .line 508
    check-cast v1, Landroidx/compose/ui/semantics/n;

    .line 510
    sget-object v4, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 512
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 515
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    .line 518
    move-result v4

    .line 519
    if-nez v1, :cond_c

    .line 521
    :cond_b
    move/from16 v3, v27

    .line 523
    goto :goto_a

    .line 524
    :cond_c
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/n;->p()I

    .line 527
    move-result v1

    .line 528
    if-ne v1, v4, :cond_b

    .line 530
    const/4 v3, 0x1

    .line 531
    :goto_a
    if-eqz v3, :cond_12

    .line 533
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 536
    move-result-object v1

    .line 537
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    .line 540
    move-result-object v3

    .line 541
    invoke-static {v1, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 544
    move-result-object v1

    .line 545
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 547
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 550
    move-result v1

    .line 551
    if-eqz v1, :cond_11

    .line 553
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 556
    move-result v1

    .line 557
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 560
    move-result-object v1

    .line 561
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->b()Landroidx/compose/ui/semantics/z;

    .line 564
    move-result-object v2

    .line 565
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 568
    move-result-object v3

    .line 569
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 572
    move-result-object v4

    .line 573
    invoke-static {v3, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 576
    move-result-object v3

    .line 577
    move-object/from16 v42, v3

    .line 579
    check-cast v42, Ljava/util/List;

    .line 581
    if-eqz v42, :cond_d

    .line 583
    const/16 v49, 0x3e

    .line 585
    const/16 v50, 0x0

    .line 587
    const-string v43, ","

    .line 589
    const/16 v44, 0x0

    .line 591
    const/16 v45, 0x0

    .line 593
    const/16 v46, 0x0

    .line 595
    const/16 v47, 0x0

    .line 597
    const/16 v48, 0x0

    .line 599
    invoke-static/range {v42 .. v50}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 602
    move-result-object v3

    .line 603
    goto :goto_b

    .line 604
    :cond_d
    move-object/from16 v3, v25

    .line 606
    :goto_b
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    .line 609
    move-result-object v2

    .line 610
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 613
    move-result-object v4

    .line 614
    invoke-static {v2, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 617
    move-result-object v2

    .line 618
    move-object/from16 v42, v2

    .line 620
    check-cast v42, Ljava/util/List;

    .line 622
    if-eqz v42, :cond_e

    .line 624
    const/16 v49, 0x3e

    .line 626
    const/16 v50, 0x0

    .line 628
    const-string v43, ","

    .line 630
    const/16 v44, 0x0

    .line 632
    const/16 v45, 0x0

    .line 634
    const/16 v46, 0x0

    .line 636
    const/16 v47, 0x0

    .line 638
    const/16 v48, 0x0

    .line 640
    invoke-static/range {v42 .. v50}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 643
    move-result-object v2

    .line 644
    goto :goto_c

    .line 645
    :cond_e
    move-object/from16 v2, v25

    .line 647
    :goto_c
    if-eqz v3, :cond_f

    .line 649
    invoke-virtual {v1, v3}, Landroid/view/accessibility/AccessibilityRecord;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 652
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 654
    :cond_f
    if-eqz v2, :cond_10

    .line 656
    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 659
    move-result-object v3

    .line 660
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 663
    :cond_10
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 666
    goto/16 :goto_9

    .line 668
    :cond_11
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 671
    move-result v1

    .line 672
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 675
    move-result-object v3

    .line 676
    const/16 v5, 0x8

    .line 678
    const/4 v6, 0x0

    .line 679
    const/16 v2, 0x800

    .line 681
    const/4 v4, 0x0

    .line 682
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 685
    goto/16 :goto_9

    .line 687
    :cond_12
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 690
    move-result v1

    .line 691
    invoke-static/range {v38 .. v38}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 694
    move-result-object v3

    .line 695
    const/16 v5, 0x8

    .line 697
    const/4 v6, 0x0

    .line 698
    const/16 v2, 0x800

    .line 700
    const/4 v4, 0x0

    .line 701
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 704
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 707
    move-result v1

    .line 708
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 711
    move-result-object v3

    .line 712
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 715
    goto/16 :goto_9

    .line 717
    :cond_13
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 720
    move-result-object v1

    .line 721
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 724
    move-result v1

    .line 725
    if-eqz v1, :cond_14

    .line 727
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 730
    move-result v1

    .line 731
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 734
    move-result-object v2

    .line 735
    const-string v3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    .line 737
    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 740
    check-cast v5, Ljava/util/List;

    .line 742
    const/16 v3, 0x800

    .line 744
    invoke-direct {v0, v1, v3, v2, v5}, Landroidx/compose/ui/platform/q;->E0(IILjava/lang/Integer;Ljava/util/List;)Z

    .line 747
    goto/16 :goto_9

    .line 749
    :cond_14
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 752
    move-result-object v1

    .line 753
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 756
    move-result v1

    .line 757
    const-wide v42, 0xffffffffL

    .line 762
    const/16 v38, 0x20

    .line 764
    const v2, 0x186a0

    .line 767
    const-string v4, ""

    .line 769
    if-eqz v1, :cond_23

    .line 771
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 774
    move-result-object v1

    .line 775
    sget-object v5, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 777
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/r;->D()Landroidx/compose/ui/semantics/j0;

    .line 780
    move-result-object v5

    .line 781
    invoke-virtual {v1, v5}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 784
    move-result v1

    .line 785
    if-eqz v1, :cond_22

    .line 787
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 790
    move-result-object v1

    .line 791
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->b0(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;

    .line 794
    move-result-object v1

    .line 795
    if-eqz v1, :cond_15

    .line 797
    goto :goto_d

    .line 798
    :cond_15
    move-object v1, v4

    .line 799
    :goto_d
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 802
    move-result-object v5

    .line 803
    invoke-direct {v0, v5}, Landroidx/compose/ui/platform/q;->b0(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;

    .line 806
    move-result-object v5

    .line 807
    if-eqz v5, :cond_16

    .line 809
    move-object v4, v5

    .line 810
    :cond_16
    invoke-direct {v0, v4, v2}, Landroidx/compose/ui/platform/q;->g1(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    .line 813
    move-result-object v5

    .line 814
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 817
    move-result v2

    .line 818
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 821
    move-result v6

    .line 822
    if-le v2, v6, :cond_17

    .line 824
    move v3, v6

    .line 825
    :goto_e
    const/16 v44, 0x1

    .line 827
    goto :goto_f

    .line 828
    :cond_17
    move v3, v2

    .line 829
    goto :goto_e

    .line 830
    :goto_f
    move/from16 v36, v2

    .line 832
    move/from16 v2, v27

    .line 834
    :goto_10
    move/from16 v45, v3

    .line 836
    if-ge v2, v3, :cond_19

    .line 838
    invoke-interface {v1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 841
    move-result v3

    .line 842
    move/from16 v46, v6

    .line 844
    invoke-interface {v4, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 847
    move-result v6

    .line 848
    if-eq v3, v6, :cond_18

    .line 850
    goto :goto_11

    .line 851
    :cond_18
    add-int/lit8 v2, v2, 0x1

    .line 853
    move/from16 v3, v45

    .line 855
    move/from16 v6, v46

    .line 857
    goto :goto_10

    .line 858
    :cond_19
    move/from16 v46, v6

    .line 860
    :goto_11
    move/from16 v3, v27

    .line 862
    :goto_12
    sub-int v6, v45, v2

    .line 864
    if-ge v3, v6, :cond_1b

    .line 866
    add-int/lit8 v6, v36, -0x1

    .line 868
    sub-int/2addr v6, v3

    .line 869
    invoke-interface {v1, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 872
    move-result v6

    .line 873
    add-int/lit8 v47, v46, -0x1

    .line 875
    move/from16 v48, v3

    .line 877
    sub-int v3, v47, v48

    .line 879
    invoke-interface {v4, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 882
    move-result v3

    .line 883
    if-eq v6, v3, :cond_1a

    .line 885
    goto :goto_13

    .line 886
    :cond_1a
    add-int/lit8 v3, v48, 0x1

    .line 888
    goto :goto_12

    .line 889
    :cond_1b
    move/from16 v48, v3

    .line 891
    :goto_13
    sub-int v3, v36, v48

    .line 893
    sub-int/2addr v3, v2

    .line 894
    sub-int v6, v46, v48

    .line 896
    sub-int/2addr v6, v2

    .line 897
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 900
    move-result-object v4

    .line 901
    sget-object v36, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 903
    move-object/from16 v45, v10

    .line 905
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    .line 908
    move-result-object v10

    .line 909
    invoke-virtual {v4, v10}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 912
    move-result v4

    .line 913
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 916
    move-result-object v10

    .line 917
    move/from16 v47, v4

    .line 919
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    .line 922
    move-result-object v4

    .line 923
    invoke-virtual {v10, v4}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 926
    move-result v4

    .line 927
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 930
    move-result-object v10

    .line 931
    move/from16 v48, v4

    .line 933
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 936
    move-result-object v4

    .line 937
    invoke-virtual {v10, v4}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 940
    move-result v4

    .line 941
    if-eqz v4, :cond_1c

    .line 943
    if-nez v47, :cond_1c

    .line 945
    if-eqz v48, :cond_1c

    .line 947
    move/from16 v10, v44

    .line 949
    goto :goto_14

    .line 950
    :cond_1c
    move/from16 v10, v27

    .line 952
    :goto_14
    if-eqz v4, :cond_1d

    .line 954
    if-eqz v47, :cond_1d

    .line 956
    if-nez v48, :cond_1d

    .line 958
    goto :goto_15

    .line 959
    :cond_1d
    move/from16 v44, v27

    .line 961
    :goto_15
    if-nez v10, :cond_1e

    .line 963
    if-eqz v44, :cond_1f

    .line 965
    :cond_1e
    move/from16 v47, v10

    .line 967
    goto :goto_16

    .line 968
    :cond_1f
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 971
    move-result v4

    .line 972
    move/from16 v47, v10

    .line 974
    const/16 v10, 0x10

    .line 976
    invoke-direct {v0, v4, v10}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 979
    move-result-object v4

    .line 980
    invoke-virtual {v4, v2}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 983
    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityRecord;->setRemovedCount(I)V

    .line 986
    invoke-virtual {v4, v6}, Landroid/view/accessibility/AccessibilityRecord;->setAddedCount(I)V

    .line 989
    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityRecord;->setBeforeText(Ljava/lang/CharSequence;)V

    .line 992
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityRecord;->getText()Ljava/util/List;

    .line 995
    move-result-object v1

    .line 996
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 999
    goto :goto_17

    .line 1000
    :goto_16
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1003
    move-result v1

    .line 1004
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1007
    move-result-object v2

    .line 1008
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1011
    move-result-object v3

    .line 1012
    invoke-static/range {v46 .. v46}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1015
    move-result-object v4

    .line 1016
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/q;->D(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 1019
    move-result-object v4

    .line 1020
    :goto_17
    const-string v1, "android.widget.EditText"

    .line 1022
    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 1025
    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1028
    if-nez v47, :cond_20

    .line 1030
    if-eqz v44, :cond_21

    .line 1032
    :cond_20
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1035
    move-result-object v1

    .line 1036
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 1039
    move-result-object v2

    .line 1040
    invoke-virtual {v1, v2}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1043
    move-result-object v1

    .line 1044
    check-cast v1, Landroidx/compose/ui/text/t4;

    .line 1046
    invoke-virtual {v1}, Landroidx/compose/ui/text/t4;->r()J

    .line 1049
    move-result-wide v1

    .line 1050
    shr-long v5, v1, v38

    .line 1052
    long-to-int v3, v5

    .line 1053
    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 1056
    and-long v1, v1, v42

    .line 1058
    long-to-int v1, v1

    .line 1059
    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 1062
    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1065
    :cond_21
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1067
    goto/16 :goto_1e

    .line 1069
    :cond_22
    move-object/from16 v45, v10

    .line 1071
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1074
    move-result v1

    .line 1075
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1078
    move-result-object v3

    .line 1079
    const/16 v5, 0x8

    .line 1081
    const/4 v6, 0x0

    .line 1082
    const/16 v2, 0x800

    .line 1084
    const/4 v4, 0x0

    .line 1085
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 1088
    goto/16 :goto_1e

    .line 1090
    :cond_23
    move-object/from16 v45, v10

    .line 1092
    const/16 v44, 0x1

    .line 1094
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 1097
    move-result-object v1

    .line 1098
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1101
    move-result v1

    .line 1102
    if-eqz v1, :cond_26

    .line 1104
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1107
    move-result-object v1

    .line 1108
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->b0(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;

    .line 1111
    move-result-object v1

    .line 1112
    if-eqz v1, :cond_25

    .line 1114
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 1117
    move-result-object v1

    .line 1118
    if-nez v1, :cond_24

    .line 1120
    goto :goto_18

    .line 1121
    :cond_24
    move-object v4, v1

    .line 1122
    :cond_25
    :goto_18
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1125
    move-result-object v1

    .line 1126
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->Q()Landroidx/compose/ui/semantics/j0;

    .line 1129
    move-result-object v3

    .line 1130
    invoke-virtual {v1, v3}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1133
    move-result-object v1

    .line 1134
    check-cast v1, Landroidx/compose/ui/text/t4;

    .line 1136
    invoke-virtual {v1}, Landroidx/compose/ui/text/t4;->r()J

    .line 1139
    move-result-wide v5

    .line 1140
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1143
    move-result v1

    .line 1144
    shr-long v2, v5, v38

    .line 1146
    long-to-int v2, v2

    .line 1147
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1150
    move-result-object v2

    .line 1151
    and-long v5, v5, v42

    .line 1153
    long-to-int v3, v5

    .line 1154
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1157
    move-result-object v3

    .line 1158
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1161
    move-result v5

    .line 1162
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1165
    move-result-object v5

    .line 1166
    const v10, 0x186a0

    .line 1169
    invoke-direct {v0, v4, v10}, Landroidx/compose/ui/platform/q;->g1(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    .line 1172
    move-result-object v4

    .line 1173
    move-object/from16 v51, v5

    .line 1175
    move-object v5, v4

    .line 1176
    move-object/from16 v4, v51

    .line 1178
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/q;->D(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 1181
    move-result-object v1

    .line 1182
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1185
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->s()I

    .line 1188
    move-result v1

    .line 1189
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->H0(I)V

    .line 1192
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1194
    goto/16 :goto_1e

    .line 1196
    :cond_26
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 1199
    move-result-object v1

    .line 1200
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1203
    move-result v1

    .line 1204
    if-nez v1, :cond_31

    .line 1206
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 1209
    move-result-object v1

    .line 1210
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1213
    move-result v1

    .line 1214
    if-eqz v1, :cond_27

    .line 1216
    goto/16 :goto_1d

    .line 1218
    :cond_27
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    .line 1221
    move-result-object v1

    .line 1222
    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1225
    move-result v1

    .line 1226
    if-eqz v1, :cond_29

    .line 1228
    const-string v1, "null cannot be cast to non-null type kotlin.Boolean"

    .line 1230
    invoke-static {v5, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1233
    check-cast v5, Ljava/lang/Boolean;

    .line 1235
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1238
    move-result v1

    .line 1239
    if-eqz v1, :cond_28

    .line 1241
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->s()I

    .line 1244
    move-result v1

    .line 1245
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1248
    move-result v1

    .line 1249
    const/16 v2, 0x8

    .line 1251
    invoke-direct {v0, v1, v2}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 1254
    move-result-object v1

    .line 1255
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 1258
    :cond_28
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->s()I

    .line 1261
    move-result v1

    .line 1262
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1265
    move-result v1

    .line 1266
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1269
    move-result-object v3

    .line 1270
    const/16 v5, 0x8

    .line 1272
    const/4 v6, 0x0

    .line 1273
    const/16 v2, 0x800

    .line 1275
    const/4 v4, 0x0

    .line 1276
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 1279
    goto/16 :goto_1e

    .line 1281
    :cond_29
    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 1283
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    .line 1286
    move-result-object v2

    .line 1287
    invoke-static {v6, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1290
    move-result v2

    .line 1291
    if-eqz v2, :cond_2e

    .line 1293
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1296
    move-result-object v2

    .line 1297
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    .line 1300
    move-result-object v3

    .line 1301
    invoke-virtual {v2, v3}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1304
    move-result-object v2

    .line 1305
    check-cast v2, Ljava/util/List;

    .line 1307
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 1310
    move-result-object v3

    .line 1311
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    .line 1314
    move-result-object v1

    .line 1315
    invoke-static {v3, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1318
    move-result-object v1

    .line 1319
    check-cast v1, Ljava/util/List;

    .line 1321
    if-eqz v1, :cond_2c

    .line 1323
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 1326
    move-result-object v3

    .line 1327
    move-object v4, v2

    .line 1328
    check-cast v4, Ljava/util/Collection;

    .line 1330
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 1333
    move-result v4

    .line 1334
    move/from16 v5, v27

    .line 1336
    :goto_19
    if-ge v5, v4, :cond_2a

    .line 1338
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1341
    move-result-object v6

    .line 1342
    check-cast v6, Landroidx/compose/ui/semantics/g;

    .line 1344
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    .line 1347
    move-result-object v6

    .line 1348
    invoke-virtual {v3, v6}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 1351
    add-int/lit8 v5, v5, 0x1

    .line 1353
    goto :goto_19

    .line 1354
    :cond_2a
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 1357
    move-result-object v2

    .line 1358
    move-object v4, v1

    .line 1359
    check-cast v4, Ljava/util/Collection;

    .line 1361
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 1364
    move-result v4

    .line 1365
    move/from16 v5, v27

    .line 1367
    :goto_1a
    if-ge v5, v4, :cond_2b

    .line 1369
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1372
    move-result-object v6

    .line 1373
    check-cast v6, Landroidx/compose/ui/semantics/g;

    .line 1375
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    .line 1378
    move-result-object v6

    .line 1379
    invoke-virtual {v2, v6}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 1382
    add-int/lit8 v5, v5, 0x1

    .line 1384
    goto :goto_1a

    .line 1385
    :cond_2b
    invoke-virtual {v3, v2}, Landroidx/collection/j3;->equals(Ljava/lang/Object;)Z

    .line 1388
    move-result v1

    .line 1389
    xor-int/lit8 v30, v1, 0x1

    .line 1391
    goto :goto_1b

    .line 1392
    :cond_2c
    check-cast v2, Ljava/util/Collection;

    .line 1394
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 1397
    move-result v1

    .line 1398
    if-nez v1, :cond_2d

    .line 1400
    move/from16 v30, v44

    .line 1402
    :cond_2d
    :goto_1b
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1404
    goto :goto_1e

    .line 1405
    :cond_2e
    instance-of v1, v5, Landroidx/compose/ui/semantics/a;

    .line 1407
    if-eqz v1, :cond_2f

    .line 1409
    check-cast v5, Landroidx/compose/ui/semantics/a;

    .line 1411
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 1414
    move-result-object v1

    .line 1415
    invoke-static {v1, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1418
    move-result-object v1

    .line 1419
    invoke-static {v5, v1}, Landroidx/compose/ui/platform/r;->a(Landroidx/compose/ui/semantics/a;Ljava/lang/Object;)Z

    .line 1422
    move-result v1

    .line 1423
    if-nez v1, :cond_30

    .line 1425
    :cond_2f
    move/from16 v30, v44

    .line 1427
    goto :goto_1c

    .line 1428
    :cond_30
    move/from16 v30, v27

    .line 1430
    :goto_1c
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1432
    goto :goto_1e

    .line 1433
    :cond_31
    :goto_1d
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 1436
    move-result-object v1

    .line 1437
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->l0(Landroidx/compose/ui/node/l0;)V

    .line 1440
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 1442
    invoke-static {v1, v8}, Landroidx/compose/ui/platform/t4;->a(Ljava/util/List;I)Landroidx/compose/ui/platform/r4;

    .line 1445
    move-result-object v1

    .line 1446
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 1449
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1452
    move-result-object v2

    .line 1453
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 1456
    move-result-object v3

    .line 1457
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1460
    move-result-object v2

    .line 1461
    check-cast v2, Landroidx/compose/ui/semantics/p;

    .line 1463
    invoke-virtual {v1, v2}, Landroidx/compose/ui/platform/r4;->g(Landroidx/compose/ui/semantics/p;)V

    .line 1466
    invoke-virtual/range {v29 .. v29}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 1469
    move-result-object v2

    .line 1470
    invoke-virtual/range {v36 .. v36}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 1473
    move-result-object v3

    .line 1474
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 1477
    move-result-object v2

    .line 1478
    check-cast v2, Landroidx/compose/ui/semantics/p;

    .line 1480
    invoke-virtual {v1, v2}, Landroidx/compose/ui/platform/r4;->j(Landroidx/compose/ui/semantics/p;)V

    .line 1483
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->w0(Landroidx/compose/ui/platform/r4;)V

    .line 1486
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 1488
    :goto_1e
    const/16 v1, 0x8

    .line 1490
    goto :goto_20

    .line 1491
    :cond_32
    move/from16 v37, v32

    .line 1493
    move-object/from16 v32, v9

    .line 1495
    move/from16 v9, v37

    .line 1497
    move/from16 v37, v1

    .line 1499
    :goto_1f
    move/from16 v41, v3

    .line 1501
    move/from16 v39, v4

    .line 1503
    move-object/from16 v40, v8

    .line 1505
    move-object/from16 v45, v10

    .line 1507
    move v8, v2

    .line 1508
    goto :goto_1e

    .line 1509
    :goto_20
    shr-long v34, v34, v1

    .line 1511
    add-int/lit8 v4, v39, 0x1

    .line 1513
    move-object/from16 v2, v32

    .line 1515
    move/from16 v32, v9

    .line 1517
    move-object v9, v2

    .line 1518
    move/from16 v31, v1

    .line 1520
    move v2, v8

    .line 1521
    move/from16 v1, v37

    .line 1523
    move-object/from16 v8, v40

    .line 1525
    move/from16 v3, v41

    .line 1527
    move-object/from16 v10, v45

    .line 1529
    goto/16 :goto_4

    .line 1531
    :cond_33
    move/from16 v37, v32

    .line 1533
    move-object/from16 v32, v9

    .line 1535
    move/from16 v9, v37

    .line 1537
    move/from16 v37, v1

    .line 1539
    move/from16 v41, v3

    .line 1541
    move-object/from16 v40, v8

    .line 1543
    move-object/from16 v45, v10

    .line 1545
    move/from16 v1, v31

    .line 1547
    move v8, v2

    .line 1548
    if-ne v7, v1, :cond_36

    .line 1550
    goto :goto_21

    .line 1551
    :cond_34
    move/from16 v37, v32

    .line 1553
    move-object/from16 v32, v9

    .line 1555
    move/from16 v9, v37

    .line 1557
    move/from16 v37, v1

    .line 1559
    move/from16 v41, v3

    .line 1561
    move-object/from16 v40, v8

    .line 1563
    move-object/from16 v45, v10

    .line 1565
    move v8, v2

    .line 1566
    :goto_21
    if-eq v9, v15, :cond_36

    .line 1568
    add-int/lit8 v1, v9, 0x1

    .line 1570
    move-object/from16 v7, p1

    .line 1572
    move v2, v8

    .line 1573
    move-object/from16 v9, v32

    .line 1575
    move-object/from16 v6, v33

    .line 1577
    move-object/from16 v8, v40

    .line 1579
    move/from16 v3, v41

    .line 1581
    move-object/from16 v10, v45

    .line 1583
    const/16 v31, 0x8

    .line 1585
    move/from16 v32, v1

    .line 1587
    move/from16 v1, v37

    .line 1589
    goto/16 :goto_3

    .line 1591
    :cond_35
    move/from16 v37, v1

    .line 1593
    move/from16 v41, v3

    .line 1595
    move-object/from16 v29, v5

    .line 1597
    move-object/from16 v40, v8

    .line 1599
    move-object/from16 v32, v9

    .line 1601
    move-object/from16 v45, v10

    .line 1603
    move v8, v2

    .line 1604
    move/from16 v30, v27

    .line 1606
    :cond_36
    if-nez v30, :cond_37

    .line 1608
    invoke-virtual/range {v24 .. v24}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 1611
    move-result-object v1

    .line 1612
    move-object/from16 v5, v29

    .line 1614
    invoke-static {v5, v1}, Landroidx/compose/ui/platform/r;->j(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/s;)Z

    .line 1617
    move-result v30

    .line 1618
    :cond_37
    if-eqz v30, :cond_38

    .line 1620
    invoke-direct {v0, v8}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 1623
    move-result v1

    .line 1624
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1627
    move-result-object v3

    .line 1628
    const/16 v5, 0x8

    .line 1630
    const/4 v6, 0x0

    .line 1631
    const/16 v2, 0x800

    .line 1633
    const/4 v4, 0x0

    .line 1634
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 1637
    :cond_38
    :goto_22
    const/16 v1, 0x8

    .line 1639
    goto :goto_23

    .line 1640
    :cond_39
    const-string v0, "no value for specified key"

    .line 1642
    invoke-static {v0}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 1645
    move-result-object v0

    .line 1646
    throw v0

    .line 1647
    :cond_3a
    move/from16 v37, v1

    .line 1649
    move/from16 v41, v3

    .line 1651
    move-object/from16 v40, v8

    .line 1653
    move-object/from16 v32, v9

    .line 1655
    move-object/from16 v45, v10

    .line 1657
    move/from16 v26, v11

    .line 1659
    move/from16 v28, v15

    .line 1661
    const/16 v27, 0x0

    .line 1663
    move v1, v4

    .line 1664
    :goto_23
    shr-long v18, v18, v1

    .line 1666
    add-int/lit8 v0, v37, 0x1

    .line 1668
    move-object/from16 v7, p1

    .line 1670
    move v4, v1

    .line 1671
    move/from16 v11, v26

    .line 1673
    move/from16 v15, v28

    .line 1675
    move-object/from16 v9, v32

    .line 1677
    move-object/from16 v8, v40

    .line 1679
    move/from16 v3, v41

    .line 1681
    move-object/from16 v10, v45

    .line 1683
    move v1, v0

    .line 1684
    move-object/from16 v0, p0

    .line 1686
    goto/16 :goto_1

    .line 1688
    :cond_3b
    move v5, v3

    .line 1689
    move v1, v4

    .line 1690
    move-object/from16 v40, v8

    .line 1692
    move-object/from16 v32, v9

    .line 1694
    move-object/from16 v45, v10

    .line 1696
    move/from16 v26, v11

    .line 1698
    const/16 v27, 0x0

    .line 1700
    if-ne v5, v1, :cond_3d

    .line 1702
    goto :goto_24

    .line 1703
    :cond_3c
    move-object/from16 v40, v8

    .line 1705
    move-object/from16 v32, v9

    .line 1707
    move-object/from16 v45, v10

    .line 1709
    move/from16 v26, v11

    .line 1711
    const/16 v27, 0x0

    .line 1713
    :goto_24
    if-eq v14, v12, :cond_3d

    .line 1715
    add-int/lit8 v14, v14, 0x1

    .line 1717
    move-object/from16 v0, p0

    .line 1719
    move-object/from16 v7, p1

    .line 1721
    move/from16 v11, v26

    .line 1723
    move-object/from16 v9, v32

    .line 1725
    move-object/from16 v8, v40

    .line 1727
    move-object/from16 v10, v45

    .line 1729
    goto/16 :goto_0

    .line 1731
    :cond_3d
    return-void
.end method

.method private final J(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 6
    invoke-virtual {p1, v0}, Landroidx/core/view/accessibility/b0;->t(Landroid/graphics/Rect;)V

    .line 9
    return-object v0
.end method

.method private final J0(Landroidx/compose/ui/node/l0;Landroidx/collection/b2;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidViewsHandler;->c()Ljava/util/HashMap;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 28
    move-result-object v0

    .line 29
    const/16 v1, 0x8

    .line 31
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    sget-object v0, Landroidx/compose/ui/platform/q$m;->b:Landroidx/compose/ui/platform/q$m;

    .line 40
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/r;->d(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;

    .line 43
    move-result-object p1

    .line 44
    :goto_0
    if-eqz p1, :cond_6

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_3

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 59
    sget-object v0, Landroidx/compose/ui/platform/q$l;->b:Landroidx/compose/ui/platform/q$l;

    .line 61
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/r;->d(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;

    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_4

    .line 67
    move-object p1, v0

    .line 68
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 71
    move-result p1

    .line 72
    invoke-virtual {p2, p1}, Landroidx/collection/b2;->G(I)Z

    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_5

    .line 78
    goto :goto_1

    .line 79
    :cond_5
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 82
    move-result v1

    .line 83
    const/4 p1, 0x1

    .line 84
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    move-result-object v3

    .line 88
    const/16 v5, 0x8

    .line 90
    const/4 v6, 0x0

    .line 91
    const/16 v2, 0x800

    .line 93
    const/4 v4, 0x0

    .line 94
    move-object v0, p0

    .line 95
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 98
    :cond_6
    :goto_1
    return-void
.end method

.method private final K()Landroidx/collection/q0;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 13
    move-result-object v0

    .line 14
    const/4 v1, -0x1

    .line 15
    sget-object v2, Landroidx/compose/ui/platform/q$g;->b:Landroidx/compose/ui/platform/q$g;

    .line 17
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/semantics/e0;->g(Landroidx/compose/ui/semantics/d0;ILkotlin/jvm/functions/Function1;)Landroidx/collection/q0;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->z:Landroidx/collection/q0;

    .line 23
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 29
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->z:Landroidx/collection/q0;

    .line 31
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    .line 33
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    .line 35
    iget-object v3, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 37
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    move-result-object v3

    .line 45
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/ui/platform/r;->k(Landroidx/collection/q0;Landroidx/collection/x1;Landroidx/collection/x1;Landroid/content/res/Resources;)V

    .line 48
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->z:Landroidx/collection/q0;

    .line 50
    return-object v0
.end method

.method private final K0(Landroidx/compose/ui/node/l0;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->z()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidViewsHandler;->c()Ljava/util/HashMap;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->Z()I

    .line 28
    move-result p1

    .line 29
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->p:Landroidx/collection/a2;

    .line 31
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroidx/compose/ui/semantics/p;

    .line 37
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->q:Landroidx/collection/a2;

    .line 39
    invoke-virtual {v1, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 42
    move-result-object v1

    .line 43
    check-cast v1, Landroidx/compose/ui/semantics/p;

    .line 45
    if-nez v0, :cond_2

    .line 47
    if-nez v1, :cond_2

    .line 49
    :goto_0
    return-void

    .line 50
    :cond_2
    const/16 v2, 0x1000

    .line 52
    invoke-direct {p0, p1, v2}, Landroidx/compose/ui/platform/q;->A(II)Landroid/view/accessibility/AccessibilityEvent;

    .line 55
    move-result-object p1

    .line 56
    if-eqz v0, :cond_3

    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/lang/Number;

    .line 68
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 71
    move-result v2

    .line 72
    float-to-int v2, v2

    .line 73
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityRecord;->setScrollX(I)V

    .line 76
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 79
    move-result-object v0

    .line 80
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Ljava/lang/Number;

    .line 86
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 89
    move-result v0

    .line 90
    float-to-int v0, v0

    .line 91
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollX(I)V

    .line 94
    :cond_3
    if-eqz v1, :cond_4

    .line 96
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Ljava/lang/Number;

    .line 106
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 109
    move-result v0

    .line 110
    float-to-int v0, v0

    .line 111
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setScrollY(I)V

    .line 114
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 117
    move-result-object v0

    .line 118
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 121
    move-result-object v0

    .line 122
    check-cast v0, Ljava/lang/Number;

    .line 124
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 127
    move-result v0

    .line 128
    float-to-int v0, v0

    .line 129
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setMaxScrollY(I)V

    .line 132
    :cond_4
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 135
    return-void
.end method

.method private final L()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/accessibilityservice/AccessibilityServiceInfo;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 7
    const/4 v1, -0x1

    .line 8
    invoke-virtual {v0, v1}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 14
    :cond_0
    return-object v0
.end method

.method private final M0(Landroidx/compose/ui/semantics/z;IIZ)Z
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->C()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {p1}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->C()Landroidx/compose/ui/semantics/j0;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/compose/ui/semantics/a;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lkotlin/jvm/functions/Function3;

    .line 44
    if-eqz p1, :cond_0

    .line 46
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    move-result-object p2

    .line 50
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    move-result-object p3

    .line 54
    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    move-result-object p4

    .line 58
    invoke-interface {p1, p2, p3, p4}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ljava/lang/Boolean;

    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    move-result p1

    .line 68
    return p1

    .line 69
    :cond_0
    return v2

    .line 70
    :cond_1
    if-ne p2, p3, :cond_2

    .line 72
    iget p4, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 74
    if-ne p3, p4, :cond_2

    .line 76
    return v2

    .line 77
    :cond_2
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    .line 80
    move-result-object v8

    .line 81
    if-nez v8, :cond_3

    .line 83
    return v2

    .line 84
    :cond_3
    if-ltz p2, :cond_4

    .line 86
    if-ne p2, p3, :cond_4

    .line 88
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 91
    move-result p4

    .line 92
    if-gt p3, p4, :cond_4

    .line 94
    goto :goto_0

    .line 95
    :cond_4
    const/4 p2, -0x1

    .line 96
    :goto_0
    iput p2, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 98
    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    .line 101
    move-result p2

    .line 102
    const/4 p3, 0x1

    .line 103
    if-lez p2, :cond_5

    .line 105
    move v2, p3

    .line 106
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 109
    move-result p2

    .line 110
    invoke-direct {p0, p2}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 113
    move-result v4

    .line 114
    const/4 p2, 0x0

    .line 115
    if-eqz v2, :cond_6

    .line 117
    iget p4, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 119
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    move-result-object p4

    .line 123
    move-object v5, p4

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    move-object v5, p2

    .line 126
    :goto_1
    if-eqz v2, :cond_7

    .line 128
    iget p4, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 130
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    move-result-object p4

    .line 134
    move-object v6, p4

    .line 135
    goto :goto_2

    .line 136
    :cond_7
    move-object v6, p2

    .line 137
    :goto_2
    if-eqz v2, :cond_8

    .line 139
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 142
    move-result p2

    .line 143
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    move-result-object p2

    .line 147
    :cond_8
    move-object v3, p0

    .line 148
    move-object v7, p2

    .line 149
    invoke-direct/range {v3 .. v8}, Landroidx/compose/ui/platform/q;->D(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;

    .line 152
    move-result-object p2

    .line 153
    invoke-direct {p0, p2}, Landroidx/compose/ui/platform/q;->D0(Landroid/view/accessibility/AccessibilityEvent;)Z

    .line 156
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 159
    move-result p1

    .line 160
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->H0(I)V

    .line 163
    return p3
.end method

.method private final N0(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->h()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    invoke-virtual {p2, v0}, Landroidx/core/view/accessibility/b0;->q1(Z)V

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->h()Landroidx/compose/ui/semantics/j0;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Ljava/lang/CharSequence;

    .line 35
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->w1(Ljava/lang/CharSequence;)V

    .line 38
    :cond_0
    return-void
.end method

.method private final O()Landroid/os/Handler;
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/ui/f;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getHandler()Landroid/os/Handler;

    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->i:Landroid/os/Handler;

    .line 14
    return-object v0
.end method

.method private static synthetic P()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic R()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final R0(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->E()Lo0/j;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lo0/j;->L()Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    const/4 p2, 0x0

    .line 12
    invoke-virtual {p1, p2}, Landroidx/core/view/accessibility/b0;->r2(Z)V

    .line 15
    :cond_0
    return-void
.end method

.method private final U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 11
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1, v3}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    move-object v0, p1

    .line 34
    check-cast v0, Ljava/util/List;

    .line 36
    const/16 v7, 0x3e

    .line 38
    const/4 v8, 0x0

    .line 39
    const-string v1, ","

    .line 41
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v6, 0x0

    .line 46
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/util/e;->r(Ljava/util/List;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    return-object p1

    .line 51
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v1, v3}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_3

    .line 65
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 68
    move-result-object p1

    .line 69
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->b0(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;

    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_2

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 78
    move-result-object p1

    .line 79
    return-object p1

    .line 80
    :cond_2
    return-object v0

    .line 81
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    .line 88
    move-result-object v1

    .line 89
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Ljava/util/List;

    .line 95
    if-eqz p1, :cond_4

    .line 97
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 100
    move-result-object p1

    .line 101
    check-cast p1, Landroidx/compose/ui/text/f;

    .line 103
    if-eqz p1, :cond_4

    .line 105
    invoke-virtual {p1}, Landroidx/compose/ui/text/f;->m()Ljava/lang/String;

    .line 108
    move-result-object p1

    .line 109
    return-object p1

    .line 110
    :cond_4
    return-object v0
.end method

.method private final V(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/b$f;
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_9

    .line 11
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_1

    .line 17
    goto/16 :goto_0

    .line 19
    :cond_1
    const/4 v2, 0x1

    .line 20
    if-eq p2, v2, :cond_8

    .line 22
    const/4 v2, 0x2

    .line 23
    if-eq p2, v2, :cond_7

    .line 25
    const/4 v2, 0x4

    .line 26
    if-eq p2, v2, :cond_3

    .line 28
    const/16 v3, 0x8

    .line 30
    if-eq p2, v3, :cond_2

    .line 32
    const/16 v3, 0x10

    .line 34
    if-eq p2, v3, :cond_3

    .line 36
    return-object v0

    .line 37
    :cond_2
    sget-object p1, Landroidx/compose/ui/platform/b$e;->d:Landroidx/compose/ui/platform/b$e$a;

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/platform/b$e$a;->a()Landroidx/compose/ui/platform/b$e;

    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/b$a;->e(Ljava/lang/String;)V

    .line 46
    return-object p1

    .line 47
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 50
    move-result-object v3

    .line 51
    sget-object v4, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 53
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/r;->i()Landroidx/compose/ui/semantics/j0;

    .line 56
    move-result-object v4

    .line 57
    invoke-virtual {v3, v4}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 60
    move-result v3

    .line 61
    if-nez v3, :cond_4

    .line 63
    return-object v0

    .line 64
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {v3}, Landroidx/compose/ui/platform/t4;->c(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/m4;

    .line 71
    move-result-object v3

    .line 72
    if-nez v3, :cond_5

    .line 74
    return-object v0

    .line 75
    :cond_5
    if-ne p2, v2, :cond_6

    .line 77
    sget-object p1, Landroidx/compose/ui/platform/b$c;->e:Landroidx/compose/ui/platform/b$c$a;

    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/platform/b$c$a;->a()Landroidx/compose/ui/platform/b$c;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, v1, v3}, Landroidx/compose/ui/platform/b$c;->j(Ljava/lang/String;Landroidx/compose/ui/text/m4;)V

    .line 86
    return-object p1

    .line 87
    :cond_6
    sget-object p2, Landroidx/compose/ui/platform/b$d;->g:Landroidx/compose/ui/platform/b$d$a;

    .line 89
    invoke-virtual {p2}, Landroidx/compose/ui/platform/b$d$a;->a()Landroidx/compose/ui/platform/b$d;

    .line 92
    move-result-object p2

    .line 93
    invoke-virtual {p2, v1, v3, p1}, Landroidx/compose/ui/platform/b$d;->j(Ljava/lang/String;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/semantics/z;)V

    .line 96
    return-object p2

    .line 97
    :cond_7
    sget-object p1, Landroidx/compose/ui/platform/b$g;->e:Landroidx/compose/ui/platform/b$g$a;

    .line 99
    iget-object p2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 101
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 108
    move-result-object p2

    .line 109
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 112
    move-result-object p2

    .line 113
    iget-object p2, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 115
    invoke-virtual {p1, p2}, Landroidx/compose/ui/platform/b$g$a;->a(Ljava/util/Locale;)Landroidx/compose/ui/platform/b$g;

    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/b$g;->e(Ljava/lang/String;)V

    .line 122
    return-object p1

    .line 123
    :cond_8
    sget-object p1, Landroidx/compose/ui/platform/b$b;->e:Landroidx/compose/ui/platform/b$b$a;

    .line 125
    iget-object p2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 127
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 130
    move-result-object p2

    .line 131
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    move-result-object p2

    .line 135
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 138
    move-result-object p2

    .line 139
    iget-object p2, p2, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    .line 141
    invoke-virtual {p1, p2}, Landroidx/compose/ui/platform/b$b$a;->a(Ljava/util/Locale;)Landroidx/compose/ui/platform/b$b;

    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/b$b;->e(Ljava/lang/String;)V

    .line 148
    return-object p1

    .line 149
    :cond_9
    :goto_0
    return-object v0
.end method

.method private final V0(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/platform/r;->g(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/text/f;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->e1(Landroidx/compose/ui/text/f;)Landroid/text/SpannableString;

    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-virtual {p2, p1}, Landroidx/core/view/accessibility/b0;->f2(Ljava/lang/CharSequence;)V

    .line 16
    return-void
.end method

.method private final W0(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$b;

    .line 3
    if-nez v0, :cond_1

    .line 5
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$c;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3;->a()Lo0/j;

    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/platform/q;->X0(Lo0/j;FF)Landroid/graphics/Rect;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public static synthetic X()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final X0(Lo0/j;FF)Landroid/graphics/Rect;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    add-float/2addr v1, p2

    .line 8
    float-to-int v1, v1

    .line 9
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 12
    move-result v2

    .line 13
    add-float/2addr v2, p3

    .line 14
    float-to-int v2, v2

    .line 15
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 18
    move-result v3

    .line 19
    add-float/2addr v3, p2

    .line 20
    float-to-int p2, v3

    .line 21
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 24
    move-result p1

    .line 25
    add-float/2addr p1, p3

    .line 26
    float-to-int p1, p1

    .line 27
    invoke-direct {v0, v1, v2, p2, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 30
    return-object v0
.end method

.method static synthetic Y0(Landroidx/compose/ui/platform/q;Lo0/j;FFILjava/lang/Object;)Landroid/graphics/Rect;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    move p2, v0

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    move p3, v0

    .line 12
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/platform/q;->X0(Lo0/j;FF)Landroid/graphics/Rect;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private final Z0(FFFF)Landroid/graphics/Rect;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    move-result p1

    .line 7
    int-to-long v1, p1

    .line 8
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 11
    move-result p1

    .line 12
    int-to-long p1, p1

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v1, v3

    .line 16
    const-wide v4, 0xffffffffL

    .line 21
    and-long/2addr p1, v4

    .line 22
    or-long/2addr p1, v1

    .line 23
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/platform/AndroidComposeView;->G(J)J

    .line 26
    move-result-wide p1

    .line 27
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 29
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 32
    move-result p3

    .line 33
    int-to-long v1, p3

    .line 34
    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 37
    move-result p3

    .line 38
    int-to-long p3, p3

    .line 39
    shl-long/2addr v1, v3

    .line 40
    and-long/2addr p3, v4

    .line 41
    or-long/2addr p3, v1

    .line 42
    invoke-virtual {v0, p3, p4}, Landroidx/compose/ui/platform/AndroidComposeView;->G(J)J

    .line 45
    move-result-wide p3

    .line 46
    new-instance v0, Landroid/graphics/Rect;

    .line 48
    shr-long v1, p1, v3

    .line 50
    long-to-int v1, v1

    .line 51
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 54
    move-result v2

    .line 55
    shr-long v6, p3, v3

    .line 57
    long-to-int v3, v6

    .line 58
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    move-result v6

    .line 62
    invoke-static {v2, v6}, Ljava/lang/Math;->min(FF)F

    .line 65
    move-result v2

    .line 66
    float-to-double v6, v2

    .line 67
    invoke-static {v6, v7}, Ljava/lang/Math;->floor(D)D

    .line 70
    move-result-wide v6

    .line 71
    double-to-float v2, v6

    .line 72
    float-to-int v2, v2

    .line 73
    and-long/2addr p1, v4

    .line 74
    long-to-int p1, p1

    .line 75
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 78
    move-result p2

    .line 79
    and-long/2addr p3, v4

    .line 80
    long-to-int p3, p3

    .line 81
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 84
    move-result p4

    .line 85
    invoke-static {p2, p4}, Ljava/lang/Math;->min(FF)F

    .line 88
    move-result p2

    .line 89
    float-to-double v4, p2

    .line 90
    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    .line 93
    move-result-wide v4

    .line 94
    double-to-float p2, v4

    .line 95
    float-to-int p2, p2

    .line 96
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 99
    move-result p4

    .line 100
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 103
    move-result v1

    .line 104
    invoke-static {p4, v1}, Ljava/lang/Math;->max(FF)F

    .line 107
    move-result p4

    .line 108
    float-to-double v3, p4

    .line 109
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 112
    move-result-wide v3

    .line 113
    double-to-float p4, v3

    .line 114
    float-to-int p4, p4

    .line 115
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 118
    move-result p1

    .line 119
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 122
    move-result p3

    .line 123
    invoke-static {p1, p3}, Ljava/lang/Math;->max(FF)F

    .line 126
    move-result p1

    .line 127
    float-to-double v3, p1

    .line 128
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 131
    move-result-wide v3

    .line 132
    double-to-float p1, v3

    .line 133
    float-to-int p1, p1

    .line 134
    invoke-direct {v0, v2, p2, p4, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 137
    return-object v0
.end method

.method public static synthetic a(Landroidx/compose/ui/platform/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/platform/q;->A0(Landroidx/compose/ui/platform/q;)V

    .line 4
    return-void
.end method

.method private final a0(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/platform/q$h;

    .line 3
    invoke-direct {v0, p3}, Landroidx/compose/ui/platform/q$h;-><init>(Landroidx/compose/ui/graphics/j5;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 13
    move-result-object p3

    .line 14
    invoke-static {p3}, Landroidx/compose/ui/node/k1;->c(Landroidx/compose/ui/node/k1;)I

    .line 17
    move-result v1

    .line 18
    and-int/lit8 v1, v1, 0x8

    .line 20
    const/4 v2, 0x1

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    if-eqz v1, :cond_8

    .line 25
    invoke-virtual {p3}, Landroidx/compose/ui/node/k1;->l()Landroidx/compose/ui/g0$d;

    .line 28
    move-result-object p3

    .line 29
    :goto_0
    if-eqz p3, :cond_8

    .line 31
    invoke-virtual {p3}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 34
    move-result v1

    .line 35
    and-int/lit8 v1, v1, 0x8

    .line 37
    if-eqz v1, :cond_7

    .line 39
    move-object v1, p3

    .line 40
    move-object v5, v3

    .line 41
    :goto_1
    if-eqz v1, :cond_7

    .line 43
    instance-of v6, v1, Landroidx/compose/ui/node/k2;

    .line 45
    if-eqz v6, :cond_0

    .line 47
    move-object v6, v1

    .line 48
    check-cast v6, Landroidx/compose/ui/node/k2;

    .line 50
    invoke-interface {v6, v0}, Landroidx/compose/ui/node/k2;->w0(Landroidx/compose/ui/semantics/k0;)V

    .line 53
    invoke-virtual {v0}, Landroidx/compose/ui/platform/q$h;->a()Z

    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_6

    .line 59
    move-object v3, v1

    .line 60
    goto :goto_4

    .line 61
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 64
    move-result v6

    .line 65
    and-int/lit8 v6, v6, 0x8

    .line 67
    if-eqz v6, :cond_6

    .line 69
    instance-of v6, v1, Landroidx/compose/ui/node/m;

    .line 71
    if-eqz v6, :cond_6

    .line 73
    move-object v6, v1

    .line 74
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 76
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 79
    move-result-object v6

    .line 80
    move v7, v4

    .line 81
    :goto_2
    if-eqz v6, :cond_5

    .line 83
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 86
    move-result v8

    .line 87
    and-int/lit8 v8, v8, 0x8

    .line 89
    if-eqz v8, :cond_4

    .line 91
    add-int/lit8 v7, v7, 0x1

    .line 93
    if-ne v7, v2, :cond_1

    .line 95
    move-object v1, v6

    .line 96
    goto :goto_3

    .line 97
    :cond_1
    if-nez v5, :cond_2

    .line 99
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 101
    const/16 v8, 0x10

    .line 103
    new-array v8, v8, [Landroidx/compose/ui/g0$d;

    .line 105
    invoke-direct {v5, v8, v4}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 108
    :cond_2
    if-eqz v1, :cond_3

    .line 110
    invoke-virtual {v5, v1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 113
    move-object v1, v3

    .line 114
    :cond_3
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 117
    :cond_4
    :goto_3
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 120
    move-result-object v6

    .line 121
    goto :goto_2

    .line 122
    :cond_5
    if-ne v7, v2, :cond_6

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 128
    move-result-object v1

    .line 129
    goto :goto_1

    .line 130
    :cond_7
    invoke-virtual {p3}, Landroidx/compose/ui/g0$d;->yb()I

    .line 133
    move-result v1

    .line 134
    and-int/lit8 v1, v1, 0x8

    .line 136
    if-eqz v1, :cond_8

    .line 138
    invoke-virtual {p3}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 141
    move-result-object p3

    .line 142
    goto :goto_0

    .line 143
    :cond_8
    :goto_4
    check-cast v3, Landroidx/compose/ui/node/k2;

    .line 145
    if-eqz v3, :cond_9

    .line 147
    invoke-interface {v3}, Landroidx/compose/ui/node/j;->z()Landroidx/compose/ui/g0$d;

    .line 150
    move-result-object p3

    .line 151
    if-eqz p3, :cond_9

    .line 153
    invoke-virtual {p3}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 156
    move-result p3

    .line 157
    if-ne p3, v2, :cond_9

    .line 159
    invoke-static {v3}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 162
    move-result-object p1

    .line 163
    invoke-static {p1}, Landroidx/compose/ui/layout/k0;->f(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;

    .line 166
    move-result-object p3

    .line 167
    invoke-interface {p3, p1, v4}, Landroidx/compose/ui/layout/j0;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 170
    move-result-object p1

    .line 171
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 174
    move-result p3

    .line 175
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 178
    move-result v0

    .line 179
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 182
    move-result v1

    .line 183
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 186
    move-result p1

    .line 187
    invoke-direct {p0, p3, v0, v1, p1}, Landroidx/compose/ui/platform/q;->Z0(FFFF)Landroid/graphics/Rect;

    .line 190
    move-result-object p1

    .line 191
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/platform/q;->a1(Landroid/graphics/Rect;Landroid/graphics/Rect;)Lo0/j;

    .line 194
    move-result-object p1

    .line 195
    return-object p1

    .line 196
    :cond_9
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 199
    move-result-object p1

    .line 200
    invoke-static {p1, v4}, Landroidx/compose/ui/layout/k0;->d(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 203
    move-result-object p1

    .line 204
    return-object p1
.end method

.method private final a1(Landroid/graphics/Rect;Landroid/graphics/Rect;)Lo0/j;
    .locals 3

    .prologue
    .line 1
    iget v0, p1, Landroid/graphics/Rect;->left:I

    .line 3
    iget v1, p2, Landroid/graphics/Rect;->left:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-float v0, v0

    .line 7
    iget v1, p1, Landroid/graphics/Rect;->top:I

    .line 9
    iget p2, p2, Landroid/graphics/Rect;->top:I

    .line 11
    sub-int/2addr v1, p2

    .line 12
    int-to-float p2, v1

    .line 13
    new-instance v1, Lo0/j;

    .line 15
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 18
    move-result v2

    .line 19
    int-to-float v2, v2

    .line 20
    add-float/2addr v2, v0

    .line 21
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 24
    move-result p1

    .line 25
    int-to-float p1, p1

    .line 26
    add-float/2addr p1, p2

    .line 27
    invoke-direct {v1, v0, p2, v2, p1}, Lo0/j;-><init>(FFFF)V

    .line 30
    return-object v1
.end method

.method public static final synthetic b(Landroidx/compose/ui/platform/q;ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/ui/platform/q;->s(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 4
    return-void
.end method

.method private final b0(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/f;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroidx/compose/ui/text/f;

    .line 13
    return-object p1
.end method

.method private final b1(Landroidx/compose/ui/graphics/y3;)[F
    .locals 6

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/16 v0, 0x8

    .line 7
    new-array v0, v0, [F

    .line 9
    check-cast p1, Landroidx/compose/ui/graphics/y3$c;

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lo0/l;->t()J

    .line 18
    move-result-wide v1

    .line 19
    const/16 v3, 0x20

    .line 21
    shr-long/2addr v1, v3

    .line 22
    long-to-int v1, v1

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    aput v1, v0, v2

    .line 30
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Lo0/l;->t()J

    .line 37
    move-result-wide v1

    .line 38
    const-wide v4, 0xffffffffL

    .line 43
    and-long/2addr v1, v4

    .line 44
    long-to-int v1, v1

    .line 45
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x1

    .line 50
    aput v1, v0, v2

    .line 52
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1}, Lo0/l;->u()J

    .line 59
    move-result-wide v1

    .line 60
    shr-long/2addr v1, v3

    .line 61
    long-to-int v1, v1

    .line 62
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v1

    .line 66
    const/4 v2, 0x2

    .line 67
    aput v1, v0, v2

    .line 69
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {v1}, Lo0/l;->u()J

    .line 76
    move-result-wide v1

    .line 77
    and-long/2addr v1, v4

    .line 78
    long-to-int v1, v1

    .line 79
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    move-result v1

    .line 83
    const/4 v2, 0x3

    .line 84
    aput v1, v0, v2

    .line 86
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lo0/l;->o()J

    .line 93
    move-result-wide v1

    .line 94
    shr-long/2addr v1, v3

    .line 95
    long-to-int v1, v1

    .line 96
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 99
    move-result v1

    .line 100
    const/4 v2, 0x4

    .line 101
    aput v1, v0, v2

    .line 103
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v1}, Lo0/l;->o()J

    .line 110
    move-result-wide v1

    .line 111
    and-long/2addr v1, v4

    .line 112
    long-to-int v1, v1

    .line 113
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 116
    move-result v1

    .line 117
    const/4 v2, 0x5

    .line 118
    aput v1, v0, v2

    .line 120
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Lo0/l;->n()J

    .line 127
    move-result-wide v1

    .line 128
    shr-long/2addr v1, v3

    .line 129
    long-to-int v1, v1

    .line 130
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 133
    move-result v1

    .line 134
    const/4 v2, 0x6

    .line 135
    aput v1, v0, v2

    .line 137
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$c;->b()Lo0/l;

    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Lo0/l;->n()J

    .line 144
    move-result-wide v1

    .line 145
    and-long/2addr v1, v4

    .line 146
    long-to-int p1, v1

    .line 147
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 150
    move-result p1

    .line 151
    const/4 v1, 0x7

    .line 152
    aput p1, v0, v1

    .line 154
    return-object v0

    .line 155
    :cond_0
    const/4 p1, 0x0

    .line 156
    return-object p1
.end method

.method public static final synthetic c(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->u(Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final c1(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Region;
    .locals 8

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/graphics/y3$a;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    new-instance v0, Landroid/graphics/Region;

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/y3$a;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$a;->a()Lo0/j;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p2, p3}, Lo0/j;->S(FF)Lo0/j;

    .line 16
    move-result-object v3

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x3

    .line 20
    const/4 v7, 0x0

    .line 21
    move-object v2, p0

    .line 22
    invoke-static/range {v2 .. v7}, Landroidx/compose/ui/platform/q;->Y0(Landroidx/compose/ui/platform/q;Lo0/j;FFILjava/lang/Object;)Landroid/graphics/Rect;

    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Landroid/graphics/Region;-><init>(Landroid/graphics/Rect;)V

    .line 29
    new-instance v1, Landroid/graphics/Region;

    .line 31
    invoke-direct {v1}, Landroid/graphics/Region;-><init>()V

    .line 34
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/y3$a;->b()Landroidx/compose/ui/graphics/d4;

    .line 37
    move-result-object p1

    .line 38
    instance-of v2, p1, Landroidx/compose/ui/graphics/v0;

    .line 40
    if-eqz v2, :cond_0

    .line 42
    check-cast p1, Landroidx/compose/ui/graphics/v0;

    .line 44
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/v0;->Y()Landroid/graphics/Path;

    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Path;->offset(FF)V

    .line 51
    invoke-virtual {v1, p1, v0}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    .line 54
    return-object v1

    .line 55
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 57
    const-string p2, "Unable to obtain android.graphics.Path"

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p1

    .line 63
    :cond_1
    const/4 p1, 0x0

    .line 64
    return-object p1
.end method

.method public static final synthetic d(Landroidx/compose/ui/platform/q;I)Landroidx/core/view/accessibility/b0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->B(I)Landroidx/core/view/accessibility/b0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d1(Landroidx/compose/ui/semantics/z;Lo0/j;)Landroid/graphics/RectF;
    .locals 10

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->y()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {p2, v1, v2}, Lo0/j;->T(J)Lo0/j;

    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->m()Lo0/j;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p2, p1}, Lo0/j;->R(Lo0/j;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-virtual {p2, p1}, Lo0/j;->K(Lo0/j;)Lo0/j;

    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, v0

    .line 29
    :goto_0
    if-eqz p1, :cond_2

    .line 31
    iget-object p2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 33
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 40
    move-result v1

    .line 41
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    move-result v0

    .line 45
    int-to-long v2, v0

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result v0

    .line 50
    int-to-long v0, v0

    .line 51
    const/16 v4, 0x20

    .line 53
    shl-long/2addr v2, v4

    .line 54
    const-wide v5, 0xffffffffL

    .line 59
    and-long/2addr v0, v5

    .line 60
    or-long/2addr v0, v2

    .line 61
    invoke-virtual {p2, v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView;->G(J)J

    .line 64
    move-result-wide v0

    .line 65
    iget-object p2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 67
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 70
    move-result v2

    .line 71
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 74
    move-result p1

    .line 75
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 78
    move-result v2

    .line 79
    int-to-long v2, v2

    .line 80
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 83
    move-result p1

    .line 84
    int-to-long v7, p1

    .line 85
    shl-long/2addr v2, v4

    .line 86
    and-long/2addr v7, v5

    .line 87
    or-long/2addr v2, v7

    .line 88
    invoke-virtual {p2, v2, v3}, Landroidx/compose/ui/platform/AndroidComposeView;->G(J)J

    .line 91
    move-result-wide p1

    .line 92
    new-instance v2, Landroid/graphics/RectF;

    .line 94
    shr-long v7, v0, v4

    .line 96
    long-to-int v3, v7

    .line 97
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    move-result v7

    .line 101
    shr-long v8, p1, v4

    .line 103
    long-to-int v4, v8

    .line 104
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 107
    move-result v8

    .line 108
    invoke-static {v7, v8}, Ljava/lang/Math;->min(FF)F

    .line 111
    move-result v7

    .line 112
    and-long/2addr v0, v5

    .line 113
    long-to-int v0, v0

    .line 114
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 117
    move-result v1

    .line 118
    and-long/2addr p1, v5

    .line 119
    long-to-int p1, p1

    .line 120
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 123
    move-result p2

    .line 124
    invoke-static {v1, p2}, Ljava/lang/Math;->min(FF)F

    .line 127
    move-result p2

    .line 128
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 131
    move-result v1

    .line 132
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 135
    move-result v3

    .line 136
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 139
    move-result v1

    .line 140
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 143
    move-result v0

    .line 144
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 147
    move-result p1

    .line 148
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 151
    move-result p1

    .line 152
    invoke-direct {v2, v7, p2, v1, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 155
    return-object v2

    .line 156
    :cond_2
    return-object v0
.end method

.method public static final synthetic e(Landroidx/compose/ui/platform/q;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 3
    return p0
.end method

.method private final e0(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method private final e1(Landroidx/compose/ui/text/f;)Landroid/text/SpannableString;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->s0()Landroidx/compose/ui/text/font/y$b;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->a()Landroidx/compose/ui/unit/e;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->F:Landroidx/compose/ui/text/platform/e0;

    .line 15
    invoke-static {p1, v1, v0, v2}, Landroidx/compose/ui/text/platform/a;->b(Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/platform/e0;)Landroid/text/SpannableString;

    .line 18
    move-result-object p1

    .line 19
    const v0, 0x186a0

    .line 22
    invoke-direct {p0, p1, v0}, Landroidx/compose/ui/platform/q;->g1(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/text/SpannableString;

    .line 28
    return-object p1
.end method

.method public static final synthetic f(Landroidx/compose/ui/platform/q;)Landroidx/collection/q0;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final f0(Landroidx/compose/ui/semantics/z;)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_0

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method private final f1(Landroidx/compose/ui/semantics/z;IZZ)Z
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->u:Ljava/lang/Integer;

    .line 7
    const/4 v2, -0x1

    .line 8
    if-nez v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v1

    .line 15
    if-eq v0, v1, :cond_1

    .line 17
    :goto_0
    iput v2, p0, Landroidx/compose/ui/platform/q;->t:I

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->s()I

    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->u:Ljava/lang/Integer;

    .line 29
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_e

    .line 36
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 42
    goto/16 :goto_8

    .line 44
    :cond_2
    invoke-direct {p0, p1, p2}, Landroidx/compose/ui/platform/q;->V(Landroidx/compose/ui/semantics/z;I)Landroidx/compose/ui/platform/b$f;

    .line 47
    move-result-object v3

    .line 48
    if-nez v3, :cond_3

    .line 50
    return v1

    .line 51
    :cond_3
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->H(Landroidx/compose/ui/semantics/z;)I

    .line 54
    move-result v4

    .line 55
    if-ne v4, v2, :cond_5

    .line 57
    if-eqz p3, :cond_4

    .line 59
    move v4, v1

    .line 60
    goto :goto_1

    .line 61
    :cond_4
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 64
    move-result v0

    .line 65
    move v4, v0

    .line 66
    :cond_5
    :goto_1
    if-eqz p3, :cond_6

    .line 68
    invoke-interface {v3, v4}, Landroidx/compose/ui/platform/b$f;->a(I)[I

    .line 71
    move-result-object v0

    .line 72
    goto :goto_2

    .line 73
    :cond_6
    invoke-interface {v3, v4}, Landroidx/compose/ui/platform/b$f;->b(I)[I

    .line 76
    move-result-object v0

    .line 77
    :goto_2
    if-nez v0, :cond_7

    .line 79
    return v1

    .line 80
    :cond_7
    aget v7, v0, v1

    .line 82
    const/4 v1, 0x1

    .line 83
    aget v8, v0, v1

    .line 85
    if-eqz p4, :cond_b

    .line 87
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->f0(Landroidx/compose/ui/semantics/z;)Z

    .line 90
    move-result p4

    .line 91
    if-eqz p4, :cond_b

    .line 93
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->I(Landroidx/compose/ui/semantics/z;)I

    .line 96
    move-result p4

    .line 97
    if-ne p4, v2, :cond_9

    .line 99
    if-eqz p3, :cond_8

    .line 101
    move p4, v7

    .line 102
    goto :goto_3

    .line 103
    :cond_8
    move p4, v8

    .line 104
    :cond_9
    :goto_3
    if-eqz p3, :cond_a

    .line 106
    move v0, v8

    .line 107
    goto :goto_5

    .line 108
    :cond_a
    move v0, v7

    .line 109
    goto :goto_5

    .line 110
    :cond_b
    if-eqz p3, :cond_c

    .line 112
    move p4, v8

    .line 113
    goto :goto_4

    .line 114
    :cond_c
    move p4, v7

    .line 115
    :goto_4
    move v0, p4

    .line 116
    :goto_5
    if-eqz p3, :cond_d

    .line 118
    const/16 p3, 0x100

    .line 120
    :goto_6
    move v5, p3

    .line 121
    goto :goto_7

    .line 122
    :cond_d
    const/16 p3, 0x200

    .line 124
    goto :goto_6

    .line 125
    :goto_7
    new-instance v3, Landroidx/compose/ui/platform/q$e;

    .line 127
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 130
    move-result-wide v9

    .line 131
    move-object v4, p1

    .line 132
    move v6, p2

    .line 133
    invoke-direct/range {v3 .. v10}, Landroidx/compose/ui/platform/q$e;-><init>(Landroidx/compose/ui/semantics/z;IIIIJ)V

    .line 136
    iput-object v3, p0, Landroidx/compose/ui/platform/q;->y:Landroidx/compose/ui/platform/q$e;

    .line 138
    invoke-direct {p0, v4, p4, v0, v1}, Landroidx/compose/ui/platform/q;->M0(Landroidx/compose/ui/semantics/z;IIZ)Z

    .line 141
    :cond_e
    :goto_8
    return v1
.end method

.method public static final synthetic g(Landroidx/compose/ui/platform/q;)Landroidx/core/view/accessibility/b0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/q;->m:Landroidx/core/view/accessibility/b0;

    .line 3
    return-object p0
.end method

.method private final g1(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;
    .locals 2
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x1L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/CharSequence;",
            ">(TT;I)TT;"
        }
    .end annotation

    .prologue
    .line 1
    if-lez p2, :cond_4

    .line 3
    if-eqz p1, :cond_3

    .line 5
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 15
    move-result v0

    .line 16
    if-gt v0, p2, :cond_1

    .line 18
    return-object p1

    .line 19
    :cond_1
    add-int/lit8 v0, p2, -0x1

    .line 21
    invoke-interface {p1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    .line 24
    move-result v1

    .line 25
    invoke-static {v1}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 31
    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 34
    move-result v1

    .line 35
    invoke-static {v1}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_2

    .line 41
    move p2, v0

    .line 42
    :cond_2
    const/4 v0, 0x0

    .line 43
    invoke-interface {p1, v0, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 46
    move-result-object p1

    .line 47
    const-string p2, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"

    .line 49
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    :cond_3
    :goto_0
    return-object p1

    .line 53
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 55
    const-string p2, "size should be greater than 0"

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1
.end method

.method public static final synthetic h(Landroidx/compose/ui/platform/q;)Landroidx/core/view/accessibility/b0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/q;->n:Landroidx/core/view/accessibility/b0;

    .line 3
    return-object p0
.end method

.method private final h0()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->h:Ljava/lang/Boolean;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 25
    invoke-static {v0}, Landroidx/core/view/accessibility/c;->e(Landroid/view/accessibility/AccessibilityManager;)Z

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method private final h1(I)V
    .locals 9

    .prologue
    .line 1
    iget v1, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 3
    if-ne v1, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 8
    const/16 v7, 0xc

    .line 10
    const/4 v8, 0x0

    .line 11
    const/16 v4, 0x80

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    move-object v2, p0

    .line 16
    move v3, p1

    .line 17
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 20
    const/16 v5, 0xc

    .line 22
    const/16 v2, 0x100

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    move-object v0, p0

    .line 27
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 30
    return-void
.end method

.method public static final synthetic i(Landroidx/compose/ui/platform/q;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/compose/ui/platform/q;->l:I

    .line 3
    return p0
.end method

.method private final i0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/q;->e:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 15
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
.end method

.method private final i1()V
    .locals 24

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/collection/b2;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    invoke-direct {v1, v2, v3, v4}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    iget-object v3, v0, Landroidx/compose/ui/platform/q;->A:Landroidx/collection/b2;

    .line 13
    iget-object v5, v3, Landroidx/collection/s0;->b:[I

    .line 15
    iget-object v3, v3, Landroidx/collection/s0;->a:[J

    .line 17
    array-length v6, v3

    .line 18
    add-int/lit8 v6, v6, -0x2

    .line 20
    const-wide/16 v7, 0x80

    .line 22
    const-wide/16 v9, 0xff

    .line 24
    const/4 v11, 0x7

    .line 25
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 30
    const/16 v14, 0x8

    .line 32
    if-ltz v6, :cond_7

    .line 34
    move v15, v2

    .line 35
    move-object/from16 v16, v3

    .line 37
    :goto_0
    aget-wide v2, v16, v15

    .line 39
    move-object/from16 v18, v5

    .line 41
    not-long v4, v2

    .line 42
    shl-long/2addr v4, v11

    .line 43
    and-long/2addr v4, v2

    .line 44
    and-long/2addr v4, v12

    .line 45
    cmp-long v4, v4, v12

    .line 47
    if-eqz v4, :cond_6

    .line 49
    sub-int v4, v15, v6

    .line 51
    not-int v4, v4

    .line 52
    ushr-int/lit8 v4, v4, 0x1f

    .line 54
    rsub-int/lit8 v4, v4, 0x8

    .line 56
    const/4 v5, 0x0

    .line 57
    :goto_1
    if-ge v5, v4, :cond_5

    .line 59
    and-long v19, v2, v9

    .line 61
    cmp-long v19, v19, v7

    .line 63
    if-gez v19, :cond_3

    .line 65
    shl-int/lit8 v19, v15, 0x3

    .line 67
    add-int v19, v19, v5

    .line 69
    move-wide/from16 v20, v7

    .line 71
    aget v7, v18, v19

    .line 73
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v8, v7}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 80
    move-result-object v8

    .line 81
    check-cast v8, Landroidx/compose/ui/semantics/b0;

    .line 83
    if-eqz v8, :cond_0

    .line 85
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 88
    move-result-object v8

    .line 89
    goto :goto_2

    .line 90
    :cond_0
    const/4 v8, 0x0

    .line 91
    :goto_2
    if-eqz v8, :cond_1

    .line 93
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 96
    move-result-object v8

    .line 97
    sget-object v19, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 99
    move-wide/from16 v22, v9

    .line 101
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v8, v9}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 108
    move-result v8

    .line 109
    if-nez v8, :cond_4

    .line 111
    goto :goto_3

    .line 112
    :cond_1
    move-wide/from16 v22, v9

    .line 114
    :goto_3
    invoke-virtual {v1, v7}, Landroidx/collection/b2;->G(I)Z

    .line 117
    iget-object v8, v0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 119
    invoke-virtual {v8, v7}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 122
    move-result-object v8

    .line 123
    check-cast v8, Landroidx/compose/ui/platform/s4;

    .line 125
    if-eqz v8, :cond_2

    .line 127
    invoke-virtual {v8}, Landroidx/compose/ui/platform/s4;->b()Landroidx/compose/ui/semantics/s;

    .line 130
    move-result-object v8

    .line 131
    if-eqz v8, :cond_2

    .line 133
    sget-object v9, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 135
    invoke-virtual {v9}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 138
    move-result-object v9

    .line 139
    invoke-static {v8, v9}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 142
    move-result-object v8

    .line 143
    check-cast v8, Ljava/lang/String;

    .line 145
    goto :goto_4

    .line 146
    :cond_2
    const/4 v8, 0x0

    .line 147
    :goto_4
    const/16 v9, 0x20

    .line 149
    invoke-direct {v0, v7, v9, v8}, Landroidx/compose/ui/platform/q;->G0(IILjava/lang/String;)V

    .line 152
    goto :goto_5

    .line 153
    :cond_3
    move-wide/from16 v20, v7

    .line 155
    move-wide/from16 v22, v9

    .line 157
    :cond_4
    :goto_5
    shr-long/2addr v2, v14

    .line 158
    add-int/lit8 v5, v5, 0x1

    .line 160
    move-wide/from16 v7, v20

    .line 162
    move-wide/from16 v9, v22

    .line 164
    goto :goto_1

    .line 165
    :cond_5
    move-wide/from16 v20, v7

    .line 167
    move-wide/from16 v22, v9

    .line 169
    if-ne v4, v14, :cond_8

    .line 171
    goto :goto_6

    .line 172
    :cond_6
    move-wide/from16 v20, v7

    .line 174
    move-wide/from16 v22, v9

    .line 176
    :goto_6
    if-eq v15, v6, :cond_8

    .line 178
    add-int/lit8 v15, v15, 0x1

    .line 180
    move-object/from16 v5, v18

    .line 182
    move-wide/from16 v7, v20

    .line 184
    move-wide/from16 v9, v22

    .line 186
    const/4 v4, 0x0

    .line 187
    goto/16 :goto_0

    .line 189
    :cond_7
    move-wide/from16 v20, v7

    .line 191
    move-wide/from16 v22, v9

    .line 193
    :cond_8
    iget-object v2, v0, Landroidx/compose/ui/platform/q;->A:Landroidx/collection/b2;

    .line 195
    invoke-virtual {v2, v1}, Landroidx/collection/b2;->Y(Landroidx/collection/s0;)Z

    .line 198
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 200
    invoke-virtual {v1}, Landroidx/collection/a2;->P()V

    .line 203
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 206
    move-result-object v1

    .line 207
    iget-object v2, v1, Landroidx/collection/q0;->b:[I

    .line 209
    iget-object v3, v1, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 211
    iget-object v1, v1, Landroidx/collection/q0;->a:[J

    .line 213
    array-length v4, v1

    .line 214
    add-int/lit8 v4, v4, -0x2

    .line 216
    if-ltz v4, :cond_d

    .line 218
    const/4 v5, 0x0

    .line 219
    :goto_7
    aget-wide v6, v1, v5

    .line 221
    not-long v8, v6

    .line 222
    shl-long/2addr v8, v11

    .line 223
    and-long/2addr v8, v6

    .line 224
    and-long/2addr v8, v12

    .line 225
    cmp-long v8, v8, v12

    .line 227
    if-eqz v8, :cond_c

    .line 229
    sub-int v8, v5, v4

    .line 231
    not-int v8, v8

    .line 232
    ushr-int/lit8 v8, v8, 0x1f

    .line 234
    rsub-int/lit8 v8, v8, 0x8

    .line 236
    const/4 v9, 0x0

    .line 237
    :goto_8
    if-ge v9, v8, :cond_b

    .line 239
    and-long v16, v6, v22

    .line 241
    cmp-long v10, v16, v20

    .line 243
    if-gez v10, :cond_a

    .line 245
    shl-int/lit8 v10, v5, 0x3

    .line 247
    add-int/2addr v10, v9

    .line 248
    aget v15, v2, v10

    .line 250
    aget-object v10, v3, v10

    .line 252
    check-cast v10, Landroidx/compose/ui/semantics/b0;

    .line 254
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 257
    move-result-object v16

    .line 258
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 261
    move-result-object v11

    .line 262
    sget-object v16, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 264
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 267
    move-result-object v12

    .line 268
    invoke-virtual {v11, v12}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 271
    move-result v11

    .line 272
    if-eqz v11, :cond_9

    .line 274
    iget-object v11, v0, Landroidx/compose/ui/platform/q;->A:Landroidx/collection/b2;

    .line 276
    invoke-virtual {v11, v15}, Landroidx/collection/b2;->G(I)Z

    .line 279
    move-result v11

    .line 280
    if-eqz v11, :cond_9

    .line 282
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 285
    move-result-object v11

    .line 286
    invoke-virtual {v11}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 289
    move-result-object v11

    .line 290
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    .line 293
    move-result-object v12

    .line 294
    invoke-virtual {v11, v12}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 297
    move-result-object v11

    .line 298
    check-cast v11, Ljava/lang/String;

    .line 300
    const/16 v12, 0x10

    .line 302
    invoke-direct {v0, v15, v12, v11}, Landroidx/compose/ui/platform/q;->G0(IILjava/lang/String;)V

    .line 305
    :cond_9
    iget-object v11, v0, Landroidx/compose/ui/platform/q;->G:Landroidx/collection/a2;

    .line 307
    new-instance v12, Landroidx/compose/ui/platform/s4;

    .line 309
    invoke-virtual {v10}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 312
    move-result-object v10

    .line 313
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 316
    move-result-object v13

    .line 317
    invoke-direct {v12, v10, v13}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 320
    invoke-virtual {v11, v15, v12}, Landroidx/collection/a2;->j0(ILjava/lang/Object;)V

    .line 323
    :cond_a
    shr-long/2addr v6, v14

    .line 324
    add-int/lit8 v9, v9, 0x1

    .line 326
    const/4 v11, 0x7

    .line 327
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 332
    goto :goto_8

    .line 333
    :cond_b
    if-ne v8, v14, :cond_d

    .line 335
    :cond_c
    if-eq v5, v4, :cond_d

    .line 337
    add-int/lit8 v5, v5, 0x1

    .line 339
    const/4 v11, 0x7

    .line 340
    const-wide v12, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 345
    goto :goto_7

    .line 346
    :cond_d
    new-instance v1, Landroidx/compose/ui/platform/s4;

    .line 348
    iget-object v2, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 350
    invoke-virtual {v2}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 353
    move-result-object v2

    .line 354
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 357
    move-result-object v2

    .line 358
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 361
    move-result-object v3

    .line 362
    invoke-direct {v1, v2, v3}, Landroidx/compose/ui/platform/s4;-><init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V

    .line 365
    iput-object v1, v0, Landroidx/compose/ui/platform/q;->H:Landroidx/compose/ui/platform/s4;

    .line 367
    return-void
.end method

.method public static final synthetic j(Landroidx/compose/ui/platform/q;)Landroidx/collection/a2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/q;->p:Landroidx/collection/a2;

    .line 3
    return-object p0
.end method

.method private final j0(Landroidx/compose/ui/semantics/z;)Z
    .locals 8
    .annotation runtime Lkotlin/Deprecated;
        message = "This method is deprecated. Use scrollOntoScreen instead."
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 16
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    .line 19
    move-result-object v3

    .line 20
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v1

    .line 28
    :goto_0
    if-eqz v0, :cond_2

    .line 30
    if-eqz v2, :cond_1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_0

    .line 39
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 42
    move-result-object v2

    .line 43
    if-eqz v2, :cond_0

    .line 45
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 47
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    .line 50
    move-result-object v3

    .line 51
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 54
    move-result-object v2

    .line 55
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    :goto_1
    if-nez v0, :cond_3

    .line 60
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->m()Lo0/j;

    .line 63
    move-result-object p1

    .line 64
    new-instance v0, Landroid/graphics/Rect;

    .line 66
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 69
    move-result v1

    .line 70
    float-to-double v1, v1

    .line 71
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 74
    move-result-wide v1

    .line 75
    double-to-float v1, v1

    .line 76
    float-to-int v1, v1

    .line 77
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 80
    move-result v2

    .line 81
    float-to-double v2, v2

    .line 82
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 85
    move-result-wide v2

    .line 86
    double-to-float v2, v2

    .line 87
    float-to-int v2, v2

    .line 88
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 91
    move-result v3

    .line 92
    float-to-double v3, v3

    .line 93
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 96
    move-result-wide v3

    .line 97
    double-to-float v3, v3

    .line 98
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 101
    move-result v3

    .line 102
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 105
    move-result p1

    .line 106
    float-to-double v4, p1

    .line 107
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 110
    move-result-wide v4

    .line 111
    double-to-float p1, v4

    .line 112
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 115
    move-result p1

    .line 116
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 119
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 121
    invoke-virtual {p1, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 124
    move-result p1

    .line 125
    return p1

    .line 126
    :cond_3
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 129
    move-result-object v1

    .line 130
    check-cast v1, Landroidx/compose/ui/node/l0;

    .line 132
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 135
    move-result-object v1

    .line 136
    invoke-static {v1}, Landroidx/compose/ui/layout/k0;->a(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 143
    move-result-object v3

    .line 144
    check-cast v3, Landroidx/compose/ui/node/l0;

    .line 146
    invoke-virtual {v3}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 149
    move-result-object v3

    .line 150
    check-cast v3, Landroidx/compose/ui/node/m1;

    .line 152
    invoke-virtual {v3}, Landroidx/compose/ui/node/m1;->h0()Landroidx/compose/ui/layout/j0;

    .line 155
    move-result-object v3

    .line 156
    if-eqz v3, :cond_4

    .line 158
    invoke-static {v3}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 161
    move-result-wide v3

    .line 162
    goto :goto_2

    .line 163
    :cond_4
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 165
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    invoke-static {}, Lo0/g;->c()J

    .line 171
    move-result-wide v3

    .line 172
    :goto_2
    invoke-virtual {v1, v3, v4}, Lo0/j;->T(J)Lo0/j;

    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->y()J

    .line 179
    move-result-wide v3

    .line 180
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->D()J

    .line 183
    move-result-wide v5

    .line 184
    invoke-static {v5, v6}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 187
    move-result-wide v5

    .line 188
    invoke-static {v3, v4, v5, v6}, Lo0/k;->c(JJ)Lo0/j;

    .line 191
    move-result-object v3

    .line 192
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 195
    move-result-object v4

    .line 196
    sget-object v5, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 198
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 201
    move-result-object v6

    .line 202
    invoke-static {v4, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 205
    move-result-object v4

    .line 206
    check-cast v4, Landroidx/compose/ui/semantics/p;

    .line 208
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 211
    move-result-object v0

    .line 212
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 215
    move-result-object v5

    .line 216
    invoke-static {v0, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 219
    move-result-object v0

    .line 220
    check-cast v0, Landroidx/compose/ui/semantics/p;

    .line 222
    invoke-virtual {v3}, Lo0/j;->t()F

    .line 225
    move-result v5

    .line 226
    invoke-virtual {v1}, Lo0/j;->t()F

    .line 229
    move-result v6

    .line 230
    sub-float/2addr v5, v6

    .line 231
    invoke-virtual {v3}, Lo0/j;->x()F

    .line 234
    move-result v6

    .line 235
    invoke-virtual {v1}, Lo0/j;->x()F

    .line 238
    move-result v7

    .line 239
    sub-float/2addr v6, v7

    .line 240
    invoke-static {v5, v6}, Landroidx/compose/ui/platform/q;->k0(FF)F

    .line 243
    move-result v5

    .line 244
    const/4 v6, 0x1

    .line 245
    if-eqz v4, :cond_5

    .line 247
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 250
    move-result v4

    .line 251
    if-ne v4, v6, :cond_5

    .line 253
    neg-float v5, v5

    .line 254
    :cond_5
    invoke-static {p1}, Landroidx/compose/ui/platform/r;->h(Landroidx/compose/ui/semantics/z;)Z

    .line 257
    move-result p1

    .line 258
    if-eqz p1, :cond_6

    .line 260
    neg-float v5, v5

    .line 261
    :cond_6
    invoke-virtual {v3}, Lo0/j;->B()F

    .line 264
    move-result p1

    .line 265
    invoke-virtual {v1}, Lo0/j;->B()F

    .line 268
    move-result v4

    .line 269
    sub-float/2addr p1, v4

    .line 270
    invoke-virtual {v3}, Lo0/j;->j()F

    .line 273
    move-result v3

    .line 274
    invoke-virtual {v1}, Lo0/j;->j()F

    .line 277
    move-result v1

    .line 278
    sub-float/2addr v3, v1

    .line 279
    invoke-static {p1, v3}, Landroidx/compose/ui/platform/q;->k0(FF)F

    .line 282
    move-result p1

    .line 283
    if-eqz v0, :cond_7

    .line 285
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 288
    move-result v0

    .line 289
    if-ne v0, v6, :cond_7

    .line 291
    neg-float p1, p1

    .line 292
    :cond_7
    if-eqz v2, :cond_8

    .line 294
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 297
    move-result-object v0

    .line 298
    check-cast v0, Lkotlin/jvm/functions/Function2;

    .line 300
    if-eqz v0, :cond_8

    .line 302
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 305
    move-result-object v1

    .line 306
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 309
    move-result-object p1

    .line 310
    invoke-interface {v0, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    move-result-object p1

    .line 314
    check-cast p1, Ljava/lang/Boolean;

    .line 316
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    move-result p1

    .line 320
    if-ne p1, v6, :cond_8

    .line 322
    return v6

    .line 323
    :cond_8
    const/4 p1, 0x0

    .line 324
    return p1
.end method

.method public static final synthetic k(Landroidx/compose/ui/platform/q;)Landroidx/collection/a2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/q;->q:Landroidx/collection/a2;

    .line 3
    return-object p0
.end method

.method private static final k0(FF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result v0

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result v1

    .line 21
    cmpg-float v0, v0, v1

    .line 23
    if-gez v0, :cond_0

    .line 25
    return p0

    .line 26
    :cond_0
    return p1

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method public static final synthetic l(Landroidx/compose/ui/platform/q;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/ui/platform/q;->o:Z

    .line 3
    return p0
.end method

.method private final l0(Landroidx/compose/ui/node/l0;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->w:Lkotlinx/coroutines/channels/p;

    .line 11
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    invoke-interface {p1, v0}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    :cond_0
    return-void
.end method

.method public static final synthetic m(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/node/l0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->l0(Landroidx/compose/ui/node/l0;)V

    .line 4
    return-void
.end method

.method public static final synthetic n(Landroidx/compose/ui/platform/q;IILandroid/os/Bundle;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/ui/platform/q;->o0(IILandroid/os/Bundle;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic o(Landroidx/compose/ui/platform/q;Landroidx/compose/ui/platform/r4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->w0(Landroidx/compose/ui/platform/r4;)V

    .line 4
    return-void
.end method

.method private final o0(IILandroid/os/Bundle;)Z
    .locals 17

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move-object/from16 v3, p3

    .line 1
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    move-result-object v4

    invoke-virtual {v4, v1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/compose/ui/semantics/b0;

    const/4 v7, 0x0

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    move-result-object v4

    if-nez v4, :cond_1

    :cond_0
    move/from16 v16, v7

    goto/16 :goto_18

    .line 2
    :cond_1
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    sget-object v6, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->y()Landroidx/compose/ui/semantics/j0;

    move-result-object v8

    invoke-static {v5, v8}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->h0()Z

    move-result v5

    if-nez v5, :cond_2

    return v7

    :cond_2
    const/16 v5, 0x40

    if-eq v2, v5, :cond_52

    const/16 v5, 0x80

    if-eq v2, v5, :cond_51

    const/16 v5, 0x100

    const/4 v9, 0x1

    if-eq v2, v5, :cond_4e

    const/16 v10, 0x200

    if-eq v2, v10, :cond_4e

    const/16 v5, 0x4000

    if-eq v2, v5, :cond_4c

    const/high16 v5, 0x20000

    if-eq v2, v5, :cond_48

    .line 4
    invoke-static {v4}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v5

    if-nez v5, :cond_3

    return v7

    :cond_3
    if-eq v2, v9, :cond_45

    const/4 v5, 0x2

    if-eq v2, v5, :cond_43

    const/4 v8, 0x0

    sparse-switch v2, :sswitch_data_0

    packed-switch v2, :pswitch_data_0

    packed-switch v2, :pswitch_data_1

    .line 5
    iget-object v3, v0, Landroidx/compose/ui/platform/q;->r:Landroidx/collection/q3;

    invoke-virtual {v3, v1}, Landroidx/collection/q3;->g(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/collection/q3;

    if-eqz v1, :cond_7

    invoke-virtual {v1, v2}, Landroidx/collection/q3;->g(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    if-nez v1, :cond_4

    goto :goto_1

    .line 6
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v2

    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    move-result-object v3

    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_5

    return v7

    .line 7
    :cond_5
    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    move v4, v7

    :goto_0
    if-ge v4, v3, :cond_7

    .line 8
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    .line 9
    check-cast v5, Landroidx/compose/ui/semantics/g;

    .line 10
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    .line 11
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/g;->a()Lkotlin/jvm/functions/Function0;

    move-result-object v1

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_6
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_7
    :goto_1
    return v7

    .line 12
    :pswitch_0
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->s()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_8

    .line 13
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_8
    return v7

    .line 14
    :pswitch_1
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->r()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_9

    .line 15
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_9

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_9
    return v7

    .line 16
    :pswitch_2
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->q()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_a

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_a

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_a
    return v7

    .line 18
    :pswitch_3
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->t()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_b

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_b

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_b
    return v7

    .line 20
    :sswitch_0
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->o()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_c

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_c
    return v7

    :sswitch_1
    if-eqz v3, :cond_e

    .line 21
    const-string v1, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_d

    goto :goto_2

    .line 22
    :cond_d
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v2

    .line 23
    sget-object v4, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v4}, Landroidx/compose/ui/semantics/r;->B()Landroidx/compose/ui/semantics/j0;

    move-result-object v4

    invoke-static {v2, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/semantics/a;

    if-eqz v2, :cond_e

    .line 24
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_e

    .line 25
    invoke-virtual {v3, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    .line 26
    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_e
    :goto_2
    return v7

    .line 27
    :sswitch_2
    sget-boolean v1, Landroidx/compose/ui/f;->h:Z

    if-eqz v1, :cond_f

    .line 28
    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/q;->z0(Landroidx/compose/ui/semantics/z;)Z

    move-result v1

    return v1

    .line 29
    :cond_f
    invoke-direct {v0, v4}, Landroidx/compose/ui/platform/q;->j0(Landroidx/compose/ui/semantics/z;)Z

    move-result v1

    return v1

    :sswitch_3
    if-eqz v3, :cond_10

    .line 30
    const-string v1, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    .line 31
    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_3

    :cond_10
    move-object v1, v8

    .line 32
    :goto_3
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v2

    .line 33
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->D()Landroidx/compose/ui/semantics/j0;

    move-result-object v3

    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/semantics/a;

    if-eqz v2, :cond_12

    .line 34
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v2

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_12

    .line 35
    new-instance v3, Landroidx/compose/ui/text/f;

    if-nez v1, :cond_11

    const-string v1, ""

    :cond_11
    invoke-direct {v3, v1, v8, v5, v8}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_12
    return v7

    .line 36
    :sswitch_4
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->f()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_13

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_13
    return v7

    .line 37
    :sswitch_5
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->b()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_14

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_14

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_14
    return v7

    .line 38
    :sswitch_6
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->g()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_15

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_15
    return v7

    .line 39
    :sswitch_7
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->e()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_16

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_16

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_16
    return v7

    .line 40
    :sswitch_8
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->u()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_17

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_17

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_17
    return v7

    :pswitch_4
    :sswitch_9
    const/16 v1, 0x1000

    if-ne v2, v1, :cond_18

    move v1, v9

    goto :goto_4

    :cond_18
    move v1, v7

    :goto_4
    const/16 v3, 0x2000

    if-ne v2, v3, :cond_19

    move v3, v9

    goto :goto_5

    :cond_19
    move v3, v7

    :goto_5
    const v5, 0x1020039

    if-ne v2, v5, :cond_1a

    move v5, v9

    goto :goto_6

    :cond_1a
    move v5, v7

    :goto_6
    const v8, 0x102003b

    if-ne v2, v8, :cond_1b

    move v8, v9

    goto :goto_7

    :cond_1b
    move v8, v7

    :goto_7
    const v10, 0x1020038

    if-ne v2, v10, :cond_1c

    move v10, v9

    goto :goto_8

    :cond_1c
    move v10, v7

    :goto_8
    const v11, 0x102003a

    if-ne v2, v11, :cond_1d

    move v2, v9

    goto :goto_9

    :cond_1d
    move v2, v7

    :goto_9
    if-nez v5, :cond_1f

    if-nez v8, :cond_1f

    if-nez v1, :cond_1f

    if-eqz v3, :cond_1e

    goto :goto_a

    :cond_1e
    move v11, v7

    goto :goto_b

    :cond_1f
    :goto_a
    move v11, v9

    :goto_b
    if-nez v10, :cond_21

    if-nez v2, :cond_21

    if-nez v1, :cond_21

    if-eqz v3, :cond_20

    goto :goto_c

    :cond_20
    move v2, v7

    goto :goto_d

    :cond_21
    :goto_c
    move v2, v9

    :goto_d
    if-nez v1, :cond_22

    if-eqz v3, :cond_28

    .line 41
    :cond_22
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->G()Landroidx/compose/ui/semantics/j0;

    move-result-object v12

    invoke-static {v1, v12}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/m;

    .line 42
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v12

    sget-object v13, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/r;->B()Landroidx/compose/ui/semantics/j0;

    move-result-object v13

    invoke-static {v12, v13}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_28

    if-eqz v12, :cond_28

    .line 43
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v2

    invoke-interface {v2}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v4

    invoke-interface {v4}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    cmpg-float v5, v2, v4

    if-gez v5, :cond_23

    move v2, v4

    .line 44
    :cond_23
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v4

    invoke-interface {v4}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v5

    invoke-interface {v5}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    cmpl-float v6, v4, v5

    if-lez v6, :cond_24

    move v4, v5

    .line 45
    :cond_24
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->d()I

    move-result v5

    if-lez v5, :cond_25

    sub-float/2addr v2, v4

    .line 46
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->d()I

    move-result v4

    add-int/2addr v4, v9

    :goto_e
    int-to-float v4, v4

    div-float/2addr v2, v4

    goto :goto_f

    :cond_25
    sub-float/2addr v2, v4

    const/16 v4, 0x14

    goto :goto_e

    :goto_f
    if-eqz v3, :cond_26

    neg-float v2, v2

    .line 47
    :cond_26
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v3

    check-cast v3, Lkotlin/jvm/functions/Function1;

    if-eqz v3, :cond_27

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/m;->b()F

    move-result v1

    add-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-interface {v3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_27
    return v7

    .line 48
    :cond_28
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/node/l0;

    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    move-result-object v1

    invoke-static {v1}, Landroidx/compose/ui/layout/k0;->a(Landroidx/compose/ui/layout/j0;)Lo0/j;

    move-result-object v1

    invoke-virtual {v1}, Lo0/j;->z()J

    move-result-wide v12

    .line 49
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    invoke-static {v1}, Landroidx/compose/ui/platform/t4;->b(Landroidx/compose/ui/semantics/s;)Ljava/lang/Float;

    move-result-object v1

    .line 50
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v9

    sget-object v14, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    move-result-object v15

    invoke-static {v9, v15}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/compose/ui/semantics/a;

    if-nez v9, :cond_29

    return v7

    .line 51
    :cond_29
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v15

    move/from16 v16, v7

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    move-result-object v7

    invoke-static {v15, v7}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/semantics/p;

    const/4 v15, 0x0

    if-eqz v7, :cond_35

    if-eqz v11, :cond_35

    if-eqz v1, :cond_2a

    .line 52
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v11

    move-object/from16 p1, v1

    goto :goto_10

    :cond_2a
    const/16 v11, 0x20

    move-object/from16 p1, v1

    shr-long v0, v12, v11

    long-to-int v0, v0

    .line 53
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v11

    :goto_10
    if-nez v5, :cond_2b

    if-eqz v3, :cond_2c

    :cond_2b
    neg-float v11, v11

    .line 54
    :cond_2c
    invoke-virtual {v7}, Landroidx/compose/ui/semantics/p;->b()Z

    move-result v0

    if-eqz v0, :cond_2d

    neg-float v11, v11

    .line 55
    :cond_2d
    invoke-static {v4}, Landroidx/compose/ui/platform/r;->h(Landroidx/compose/ui/semantics/z;)Z

    move-result v0

    if-eqz v0, :cond_2f

    if-nez v5, :cond_2e

    if-eqz v8, :cond_2f

    :cond_2e
    neg-float v11, v11

    .line 56
    :cond_2f
    invoke-static {v7, v11}, Landroidx/compose/ui/platform/q;->p0(Landroidx/compose/ui/semantics/p;F)Z

    move-result v0

    if-eqz v0, :cond_36

    .line 57
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->r()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v0

    if-nez v0, :cond_32

    .line 58
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->s()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v0

    if-eqz v0, :cond_30

    goto :goto_11

    .line 59
    :cond_30
    invoke-virtual {v9}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function2;

    if-eqz v0, :cond_31

    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_31
    return v16

    :cond_32
    :goto_11
    cmpl-float v0, v11, v15

    if-lez v0, :cond_33

    .line 60
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->s()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    goto :goto_12

    .line 61
    :cond_33
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->r()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    :goto_12
    if-eqz v0, :cond_34

    .line 62
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function0;

    if-eqz v0, :cond_34

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_34
    return v16

    :cond_35
    move-object/from16 p1, v1

    .line 63
    :cond_36
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/p;

    if-eqz v0, :cond_3f

    if-eqz v2, :cond_3f

    if-eqz p1, :cond_37

    .line 64
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_13

    :cond_37
    const-wide v1, 0xffffffffL

    and-long/2addr v1, v12

    long-to-int v1, v1

    .line 65
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    :goto_13
    if-nez v10, :cond_38

    if-eqz v3, :cond_39

    :cond_38
    neg-float v1, v1

    .line 66
    :cond_39
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/p;->b()Z

    move-result v2

    if-eqz v2, :cond_3a

    neg-float v1, v1

    .line 67
    :cond_3a
    invoke-static {v0, v1}, Landroidx/compose/ui/platform/q;->p0(Landroidx/compose/ui/semantics/p;F)Z

    move-result v0

    if-eqz v0, :cond_3f

    .line 68
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->t()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v0

    if-nez v0, :cond_3d

    .line 69
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->q()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v0

    if-eqz v0, :cond_3b

    goto :goto_14

    .line 70
    :cond_3b
    invoke-virtual {v9}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function2;

    if-eqz v0, :cond_3c

    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_3c
    return v16

    :cond_3d
    :goto_14
    cmpl-float v0, v1, v15

    if-lez v0, :cond_3e

    .line 71
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->q()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    goto :goto_15

    .line 72
    :cond_3e
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->t()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    :goto_15
    if-eqz v0, :cond_3f

    .line 73
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function0;

    if-eqz v0, :cond_3f

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_3f
    return v16

    :sswitch_a
    move/from16 v16, v7

    .line 74
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    sget-object v1, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/r;->p()Landroidx/compose/ui/semantics/j0;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    if-eqz v0, :cond_40

    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function0;

    if-eqz v0, :cond_40

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_40
    return v16

    :sswitch_b
    move/from16 v16, v7

    .line 75
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v0

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->m()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v0, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/semantics/a;

    if-eqz v0, :cond_41

    invoke-virtual {v0}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v0

    check-cast v0, Lkotlin/jvm/functions/Function0;

    if-eqz v0, :cond_41

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v8, v0

    check-cast v8, Ljava/lang/Boolean;

    :cond_41
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object/from16 v0, p0

    .line 76
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    if-eqz v8, :cond_42

    .line 77
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_42
    return v16

    :cond_43
    move/from16 v16, v7

    .line 78
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v8}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_44

    .line 79
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    move-result-object v1

    .line 80
    sget-object v2, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    move-result v2

    move/from16 v3, v16

    .line 82
    invoke-interface {v1, v3, v9, v9, v2}, Landroidx/compose/ui/focus/y;->s(ZZZI)Z

    return v9

    :cond_44
    move/from16 v3, v16

    return v3

    .line 83
    :cond_45
    iget-object v1, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroid/view/View;->isInTouchMode()Z

    move-result v1

    if-eqz v1, :cond_46

    iget-object v1, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v1}, Landroid/view/View;->requestFocusFromTouch()Z

    .line 84
    :cond_46
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->x()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_47

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_47

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_47
    const/16 v16, 0x0

    return v16

    :cond_48
    const/4 v1, -0x1

    if-eqz v3, :cond_49

    .line 85
    const-string v2, "ACTION_ARGUMENT_SELECTION_START_INT"

    .line 86
    invoke-virtual {v3, v2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v2

    goto :goto_16

    :cond_49
    move v2, v1

    :goto_16
    if-eqz v3, :cond_4a

    .line 87
    const-string v5, "ACTION_ARGUMENT_SELECTION_END_INT"

    .line 88
    invoke-virtual {v3, v5, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v1

    :cond_4a
    const/4 v3, 0x0

    .line 89
    invoke-direct {v0, v4, v2, v1, v3}, Landroidx/compose/ui/platform/q;->M0(Landroidx/compose/ui/semantics/z;IIZ)Z

    move-result v7

    if-eqz v7, :cond_4b

    .line 90
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v1

    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->B0(I)I

    move-result v1

    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    .line 91
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    :cond_4b
    return v7

    .line 92
    :cond_4c
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    sget-object v2, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v2}, Landroidx/compose/ui/semantics/r;->c()Landroidx/compose/ui/semantics/j0;

    move-result-object v2

    invoke-static {v1, v2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/compose/ui/semantics/a;

    if-eqz v1, :cond_4d

    invoke-virtual {v1}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    move-result-object v1

    check-cast v1, Lkotlin/jvm/functions/Function0;

    if-eqz v1, :cond_4d

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    return v1

    :cond_4d
    const/16 v16, 0x0

    return v16

    :cond_4e
    if-eqz v3, :cond_50

    .line 93
    const-string v1, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    .line 94
    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 95
    const-string v6, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    .line 96
    invoke-virtual {v3, v6}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v3

    if-ne v2, v5, :cond_4f

    move v7, v9

    goto :goto_17

    :cond_4f
    const/4 v7, 0x0

    .line 97
    :goto_17
    invoke-direct {v0, v4, v1, v7, v3}, Landroidx/compose/ui/platform/q;->f1(Landroidx/compose/ui/semantics/z;IZZ)Z

    move-result v1

    return v1

    :cond_50
    const/16 v16, 0x0

    return v16

    .line 98
    :cond_51
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/q;->z(I)Z

    move-result v1

    return v1

    .line 99
    :cond_52
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/q;->u0(I)Z

    move-result v1

    return v1

    :goto_18
    return v16

    .line 4
    nop

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_b
        0x20 -> :sswitch_a
        0x1000 -> :sswitch_9
        0x2000 -> :sswitch_9
        0x8000 -> :sswitch_8
        0x10000 -> :sswitch_7
        0x40000 -> :sswitch_6
        0x80000 -> :sswitch_5
        0x100000 -> :sswitch_4
        0x200000 -> :sswitch_3
        0x1020036 -> :sswitch_2
        0x102003d -> :sswitch_1
        0x1020054 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x1020038
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1020046
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final synthetic p(Landroidx/compose/ui/platform/q;I)I
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final p0(Landroidx/compose/ui/semantics/p;F)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-gez v1, :cond_0

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Ljava/lang/Number;

    .line 16
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 19
    move-result v1

    .line 20
    cmpl-float v1, v1, v0

    .line 22
    if-gtz v1, :cond_1

    .line 24
    :cond_0
    cmpl-float p1, p1, v0

    .line 26
    if-lez p1, :cond_2

    .line 28
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Ljava/lang/Number;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Ljava/lang/Number;

    .line 52
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 55
    move-result p0

    .line 56
    cmpg-float p0, p1, p0

    .line 58
    if-gez p0, :cond_2

    .line 60
    :cond_1
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_2
    const/4 p0, 0x0

    .line 63
    return p0
.end method

.method public static final synthetic q(Landroidx/compose/ui/platform/q;Landroidx/core/view/accessibility/b0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->m:Landroidx/core/view/accessibility/b0;

    .line 3
    return-void
.end method

.method private final q0(ILandroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V
    .locals 22

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    .line 1
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    .line 2
    const-string v5, "android.view.View"

    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 3
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    sget-object v6, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->g()Landroidx/compose/ui/semantics/j0;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 4
    const-string v5, "android.widget.EditText"

    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 5
    :cond_0
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->N()Landroidx/compose/ui/semantics/j0;

    move-result-object v7

    invoke-virtual {v5, v7}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 6
    const-string v5, "android.widget.TextView"

    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 7
    :cond_1
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->H()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/n;

    if-eqz v5, :cond_7

    .line 8
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->H()Z

    move-result v6

    if-nez v6, :cond_2

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_6

    .line 9
    :cond_2
    sget-object v6, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    move-result v6

    .line 11
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v7

    if-ne v7, v6, :cond_3

    .line 12
    sget v6, Landroidx/compose/ui/i0$c;->s:I

    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->X1(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 13
    :cond_3
    invoke-static {}, Landroidx/compose/ui/semantics/n;->g()I

    move-result v6

    .line 14
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v7

    if-ne v7, v6, :cond_4

    .line 15
    sget v6, Landroidx/compose/ui/i0$c;->r:I

    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->X1(Ljava/lang/CharSequence;)V

    goto :goto_0

    .line 16
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v6

    invoke-static {v6}, Landroidx/compose/ui/platform/t4;->e(I)Ljava/lang/String;

    move-result-object v6

    .line 17
    invoke-static {}, Landroidx/compose/ui/semantics/n;->e()I

    move-result v7

    .line 18
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v8

    if-ne v8, v7, :cond_5

    .line 19
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->L()Z

    move-result v7

    if-nez v7, :cond_5

    .line 20
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v7

    invoke-virtual {v7}, Landroidx/compose/ui/semantics/s;->t()Z

    move-result v7

    if-eqz v7, :cond_6

    .line 21
    :cond_5
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 22
    :cond_6
    :goto_0
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    :cond_7
    iget-object v6, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->P1(Ljava/lang/CharSequence;)V

    .line 24
    invoke-static {v3}, Landroidx/compose/ui/semantics/e0;->o(Landroidx/compose/ui/semantics/z;)Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->D1(Z)V

    .line 25
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->h0()Z

    move-result v6

    .line 26
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    move-result-object v7

    .line 27
    move-object v8, v7

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    move v11, v10

    :goto_1
    const/4 v12, -0x1

    if-ge v10, v8, :cond_e

    .line 28
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    .line 29
    check-cast v13, Landroidx/compose/ui/semantics/z;

    .line 30
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    move-result-object v14

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v15

    .line 31
    invoke-virtual {v14, v15}, Landroidx/collection/q0;->e(I)Z

    move-result v14

    if-eqz v14, :cond_d

    .line 32
    iget-object v14, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v14}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    move-result-object v14

    invoke-virtual {v14}, Landroidx/compose/ui/platform/AndroidViewsHandler;->c()Ljava/util/HashMap;

    move-result-object v14

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->u()Landroidx/compose/ui/node/l0;

    move-result-object v15

    invoke-virtual {v14, v15}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 33
    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v15

    if-ne v15, v12, :cond_8

    goto :goto_4

    :cond_8
    if-eqz v14, :cond_9

    .line 34
    invoke-virtual {v2, v14}, Landroidx/core/view/accessibility/b0;->c(Landroid/view/View;)V

    goto :goto_3

    .line 35
    :cond_9
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    move-result-object v12

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v14

    invoke-virtual {v12, v14}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/compose/ui/semantics/b0;

    if-eqz v12, :cond_a

    .line 36
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    move-result-object v12

    if-eqz v12, :cond_a

    .line 37
    invoke-virtual {v12}, Landroidx/compose/ui/semantics/z;->r()Landroidx/compose/ui/semantics/s;

    move-result-object v12

    if-eqz v12, :cond_a

    .line 38
    sget-object v14, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/f0;->y()Landroidx/compose/ui/semantics/j0;

    move-result-object v14

    invoke-static {v12, v14}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v12

    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    invoke-static {v12, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    goto :goto_2

    :cond_a
    move v12, v9

    :goto_2
    if-nez v6, :cond_b

    if-nez v12, :cond_c

    .line 40
    :cond_b
    iget-object v12, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v14

    invoke-virtual {v2, v12, v14}, Landroidx/core/view/accessibility/b0;->d(Landroid/view/View;I)V

    .line 41
    :cond_c
    :goto_3
    iget-object v12, v0, Landroidx/compose/ui/platform/q;->L:Landroidx/collection/x1;

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v13

    .line 42
    invoke-virtual {v12, v13, v11}, Landroidx/collection/x1;->k0(II)V

    add-int/lit8 v11, v11, 0x1

    :cond_d
    :goto_4
    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_1

    .line 43
    :cond_e
    iget v6, v0, Landroidx/compose/ui/platform/q;->k:I

    const/4 v7, 0x1

    if-ne v1, v6, :cond_f

    .line 44
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b1(Z)V

    .line 45
    sget-object v6, Landroidx/core/view/accessibility/b0$a;->m:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    goto :goto_5

    .line 46
    :cond_f
    invoke-virtual {v2, v9}, Landroidx/core/view/accessibility/b0;->b1(Z)V

    .line 47
    sget-object v6, Landroidx/core/view/accessibility/b0$a;->l:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 48
    :goto_5
    invoke-direct {v0, v3, v2}, Landroidx/compose/ui/platform/q;->V0(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V

    .line 49
    invoke-direct {v0, v3, v2}, Landroidx/compose/ui/platform/q;->N0(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V

    .line 50
    invoke-static {v3, v4}, Landroidx/compose/ui/platform/r;->f(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->e2(Ljava/lang/CharSequence;)V

    .line 51
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->e(Landroidx/compose/ui/semantics/z;)Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->i1(Z)V

    .line 52
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    sget-object v8, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->S()Landroidx/compose/ui/semantics/j0;

    move-result-object v10

    invoke-static {v6, v10}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lx0/a;

    if-eqz v6, :cond_12

    .line 53
    sget-object v10, Lx0/a;->On:Lx0/a;

    if-ne v6, v10, :cond_10

    .line 54
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->j1(Z)V

    goto :goto_6

    .line 55
    :cond_10
    sget-object v10, Lx0/a;->Off:Lx0/a;

    if-ne v6, v10, :cond_11

    .line 56
    invoke-virtual {v2, v9}, Landroidx/core/view/accessibility/b0;->j1(Z)V

    .line 57
    :cond_11
    :goto_6
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    :cond_12
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    move-result-object v10

    invoke-static {v6, v10}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    if-eqz v6, :cond_15

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 59
    sget-object v10, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    move-result v10

    if-nez v5, :cond_13

    goto :goto_7

    .line 61
    :cond_13
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v11

    if-ne v11, v10, :cond_14

    .line 62
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->a2(Z)V

    goto :goto_8

    .line 63
    :cond_14
    :goto_7
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->j1(Z)V

    .line 64
    :goto_8
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    :cond_15
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/s;->t()Z

    move-result v6

    if-eqz v6, :cond_16

    .line 66
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_18

    .line 67
    :cond_16
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    .line 68
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-static {v6, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_17

    .line 69
    invoke-static {v6}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    goto :goto_9

    :cond_17
    const/4 v6, 0x0

    .line 70
    :goto_9
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->p1(Ljava/lang/CharSequence;)V

    .line 71
    :cond_18
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->M()Landroidx/compose/ui/semantics/j0;

    move-result-object v8

    invoke-static {v6, v8}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_1b

    move-object v8, v3

    :goto_a
    if-eqz v8, :cond_1a

    .line 72
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v11

    sget-object v13, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/g0;->b()Landroidx/compose/ui/semantics/j0;

    move-result-object v14

    invoke-virtual {v11, v14}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v11

    if-eqz v11, :cond_19

    .line 73
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v8

    invoke-virtual {v13}, Landroidx/compose/ui/semantics/g0;->b()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-virtual {v8, v11}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    goto :goto_b

    .line 74
    :cond_19
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    move-result-object v8

    goto :goto_a

    :cond_1a
    move v8, v9

    :goto_b
    if-eqz v8, :cond_1b

    .line 75
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->q2(Ljava/lang/String;)V

    .line 76
    :cond_1b
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    sget-object v8, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->k()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-static {v6, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Unit;

    if-eqz v6, :cond_1c

    .line 77
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->B1(Z)V

    .line 78
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    :cond_1c
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->P()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-static {v6, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lkotlin/Unit;

    if-eqz v6, :cond_1d

    .line 80
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->g2(Z)V

    .line 81
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_1d
    if-eq v1, v12, :cond_1e

    .line 82
    iget-object v6, v0, Landroidx/compose/ui/platform/q;->L:Landroidx/collection/x1;

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->s()I

    move-result v11

    invoke-virtual {v6, v11, v12}, Landroidx/collection/h0;->r(II)I

    move-result v6

    if-eq v6, v12, :cond_1e

    .line 83
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->t1(I)V

    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    :cond_1e
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->F()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-virtual {v6, v11}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->T1(Z)V

    .line 85
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->w()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-static {v6, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v6, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    .line 86
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->u1(Z)V

    .line 87
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->D()Landroidx/compose/ui/semantics/j0;

    move-result-object v13

    invoke-static {v6, v13}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    if-eqz v6, :cond_1f

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_c

    :cond_1f
    move v6, v12

    .line 88
    :goto_c
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->L1(I)V

    .line 89
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->v1(Z)V

    .line 90
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    move-result-object v13

    invoke-virtual {v6, v13}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->y1(Z)V

    .line 91
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->z0()Z

    move-result v6

    const/4 v13, 0x2

    if-eqz v6, :cond_21

    .line 92
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->j()Landroidx/compose/ui/semantics/j0;

    move-result-object v14

    invoke-virtual {v6, v14}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->z1(Z)V

    .line 93
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->A0()Z

    move-result v6

    if-eqz v6, :cond_20

    .line 94
    invoke-virtual {v2, v13}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 95
    iput v1, v0, Landroidx/compose/ui/platform/q;->l:I

    goto :goto_d

    .line 96
    :cond_20
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->a(I)V

    .line 97
    :cond_21
    :goto_d
    invoke-static {v3}, Landroidx/compose/ui/semantics/e0;->m(Landroidx/compose/ui/semantics/z;)Z

    move-result v6

    xor-int/2addr v6, v7

    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->r2(Z)V

    .line 98
    sget-boolean v6, Landroidx/compose/ui/l;->j:Z

    if-eqz v6, :cond_23

    .line 99
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->H()Z

    move-result v6

    if-eqz v6, :cond_22

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    move-result-object v6

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    goto :goto_e

    :cond_22
    move-object v6, v3

    .line 100
    :goto_e
    invoke-direct {v0, v2, v6}, Landroidx/compose/ui/platform/q;->R0(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V

    .line 101
    :cond_23
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->C()Landroidx/compose/ui/semantics/j0;

    move-result-object v14

    invoke-static {v6, v14}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/semantics/k;

    if-eqz v6, :cond_28

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/k;->i()I

    move-result v6

    .line 102
    sget-object v14, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Landroidx/compose/ui/semantics/k;->b()I

    move-result v14

    if-ne v6, v14, :cond_24

    move v14, v7

    goto :goto_f

    :cond_24
    move v14, v9

    :goto_f
    if-eqz v14, :cond_26

    :cond_25
    move v6, v7

    goto :goto_11

    .line 104
    :cond_26
    invoke-static {}, Landroidx/compose/ui/semantics/k;->a()I

    move-result v14

    if-ne v6, v14, :cond_27

    move v6, v7

    goto :goto_10

    :cond_27
    move v6, v9

    :goto_10
    if-eqz v6, :cond_25

    move v6, v13

    .line 105
    :goto_11
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->J1(I)V

    .line 106
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    :cond_28
    invoke-virtual {v2, v9}, Landroidx/core/view/accessibility/b0;->l1(Z)V

    .line 108
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    sget-object v14, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->m()Landroidx/compose/ui/semantics/j0;

    move-result-object v15

    invoke-static {v6, v15}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/compose/ui/semantics/a;

    if-eqz v6, :cond_32

    .line 109
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v15

    move/from16 v16, v13

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->J()Landroidx/compose/ui/semantics/j0;

    move-result-object v13

    invoke-static {v15, v13}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v13

    invoke-static {v13, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    .line 110
    sget-object v13, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    move-result v13

    if-nez v5, :cond_2a

    :cond_29
    move v13, v9

    goto :goto_12

    .line 112
    :cond_2a
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v15

    if-ne v15, v13, :cond_29

    move v13, v7

    :goto_12
    if-nez v13, :cond_2e

    .line 113
    invoke-static {}, Landroidx/compose/ui/semantics/n;->f()I

    move-result v13

    if-nez v5, :cond_2c

    :cond_2b
    move v5, v9

    goto :goto_13

    .line 114
    :cond_2c
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/n;->p()I

    move-result v5

    if-ne v5, v13, :cond_2b

    move v5, v7

    :goto_13
    if-eqz v5, :cond_2d

    goto :goto_14

    :cond_2d
    move v5, v9

    goto :goto_15

    :cond_2e
    :goto_14
    move v5, v7

    :goto_15
    if-eqz v5, :cond_30

    if-eqz v5, :cond_2f

    if-nez v11, :cond_2f

    goto :goto_16

    :cond_2f
    move v5, v9

    goto :goto_17

    :cond_30
    :goto_16
    move v5, v7

    .line 115
    :goto_17
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->l1(Z)V

    .line 116
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v5

    if-eqz v5, :cond_31

    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->s0()Z

    move-result v5

    if-eqz v5, :cond_31

    .line 117
    new-instance v5, Landroidx/core/view/accessibility/b0$a;

    const/16 v11, 0x10

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v11, v6}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 118
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 119
    :cond_31
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_18

    :cond_32
    move/from16 v16, v13

    .line 120
    :goto_18
    invoke-virtual {v2, v9}, Landroidx/core/view/accessibility/b0;->K1(Z)V

    .line 121
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->p()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_34

    .line 122
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->K1(Z)V

    .line 123
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v6

    if-eqz v6, :cond_33

    .line 124
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/16 v11, 0x20

    .line 125
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    .line 126
    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 127
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 128
    :cond_33
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
    :cond_34
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->c()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_35

    .line 130
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/16 v11, 0x4000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 131
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 132
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    :cond_35
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v5

    if-eqz v5, :cond_3a

    .line 134
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->D()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_36

    .line 135
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/high16 v11, 0x200000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 136
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 137
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    :cond_36
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->o()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_37

    .line 139
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const v11, 0x1020054

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 140
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 141
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    :cond_37
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->e()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_38

    .line 143
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/high16 v11, 0x10000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 144
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 145
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 146
    :cond_38
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->u()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_3a

    .line 147
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->A0()Z

    move-result v6

    if-eqz v6, :cond_39

    iget-object v6, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v6}, Landroidx/compose/ui/platform/AndroidComposeView;->L1()Landroidx/compose/ui/platform/f;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/compose/ui/platform/f;->c()Z

    move-result v6

    if-eqz v6, :cond_39

    .line 148
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const v11, 0x8000

    .line 149
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    .line 150
    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 151
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 152
    :cond_39
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    :cond_3a
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_3c

    .line 154
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_3b

    goto :goto_19

    :cond_3b
    move v5, v9

    goto :goto_1a

    :cond_3c
    :goto_19
    move v5, v7

    :goto_1a
    if-nez v5, :cond_40

    .line 155
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/q;->I(Landroidx/compose/ui/semantics/z;)I

    move-result v5

    .line 156
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/q;->H(Landroidx/compose/ui/semantics/z;)I

    move-result v6

    .line 157
    invoke-virtual {v2, v5, v6}, Landroidx/core/view/accessibility/b0;->i2(II)V

    .line 158
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->C()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    .line 159
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    if-eqz v5, :cond_3d

    .line 160
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    goto :goto_1b

    :cond_3d
    const/4 v5, 0x0

    :goto_1b
    const/high16 v11, 0x20000

    .line 161
    invoke-direct {v6, v11, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 162
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    const/16 v5, 0x100

    .line 163
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->a(I)V

    const/16 v5, 0x200

    .line 164
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->a(I)V

    const/16 v5, 0xb

    .line 165
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->N1(I)V

    .line 166
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->d()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 167
    check-cast v5, Ljava/util/Collection;

    if-eqz v5, :cond_3f

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_3e

    goto :goto_1c

    :cond_3e
    move v5, v9

    goto :goto_1d

    :cond_3f
    :goto_1c
    move v5, v7

    :goto_1d
    if-eqz v5, :cond_40

    .line 168
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->i()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v5

    if-eqz v5, :cond_40

    .line 169
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->c(Landroidx/compose/ui/semantics/z;)Z

    move-result v5

    if-nez v5, :cond_40

    .line 170
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->Q()I

    move-result v5

    or-int/lit8 v5, v5, 0x14

    .line 171
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->N1(I)V

    .line 172
    :cond_40
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 173
    const-string v6, "androidx.compose.ui.semantics.id"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->a0()Ljava/lang/CharSequence;

    move-result-object v6

    if-eqz v6, :cond_42

    invoke-interface {v6}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-nez v6, :cond_41

    goto :goto_1e

    :cond_41
    move v6, v9

    goto :goto_1f

    :cond_42
    :goto_1e
    move v6, v7

    :goto_1f
    if-nez v6, :cond_43

    .line 175
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/r;->i()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-virtual {v6, v11}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v6

    if-eqz v6, :cond_43

    .line 176
    const-string v6, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 177
    :cond_43
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->M()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-virtual {v6, v11}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v6

    if-eqz v6, :cond_44

    .line 178
    const-string v6, "androidx.compose.ui.semantics.testTag"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 179
    :cond_44
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/f0;->K()Landroidx/compose/ui/semantics/j0;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v6

    if-eqz v6, :cond_45

    .line 180
    const-string v6, "androidx.compose.ui.semantics.shapeType"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 181
    const-string v6, "androidx.compose.ui.semantics.shapeRect"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 182
    const-string v6, "androidx.compose.ui.semantics.shapeCorners"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    const-string v6, "androidx.compose.ui.semantics.shapeRegion"

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    :cond_45
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/s;->m()Landroidx/collection/j3;

    move-result-object v6

    if-eqz v6, :cond_4b

    .line 185
    iget-object v8, v6, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 186
    iget-object v6, v6, Landroidx/collection/j3;->a:[J

    .line 187
    array-length v11, v6

    add-int/lit8 v11, v11, -0x2

    if-ltz v11, :cond_4a

    move v13, v9

    .line 188
    :goto_20
    aget-wide v14, v6, v13

    not-long v9, v14

    const/16 v17, 0x7

    shl-long v9, v9, v17

    and-long/2addr v9, v14

    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v9, v9, v17

    cmp-long v9, v9, v17

    if-eqz v9, :cond_49

    sub-int v9, v13, v11

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    const/16 v10, 0x8

    rsub-int/lit8 v9, v9, 0x8

    const/4 v12, 0x0

    :goto_21
    if-ge v12, v9, :cond_48

    const-wide/16 v18, 0xff

    and-long v18, v14, v18

    const-wide/16 v20, 0x80

    cmp-long v18, v18, v20

    if-gez v18, :cond_46

    move/from16 v18, v7

    goto :goto_22

    :cond_46
    const/16 v18, 0x0

    :goto_22
    if-eqz v18, :cond_47

    shl-int/lit8 v18, v13, 0x3

    add-int v18, v18, v12

    .line 189
    aget-object v18, v8, v18

    check-cast v18, Landroidx/compose/ui/semantics/j0;

    .line 190
    invoke-virtual/range {v18 .. v18}, Landroidx/compose/ui/semantics/j0;->a()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_47

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_47
    shr-long/2addr v14, v10

    add-int/lit8 v12, v12, 0x1

    const/4 v7, 0x1

    goto :goto_21

    :cond_48
    if-ne v9, v10, :cond_4a

    :cond_49
    if-eq v13, v11, :cond_4a

    add-int/lit8 v13, v13, 0x1

    const/4 v7, 0x1

    const/4 v9, 0x0

    const/4 v12, -0x1

    goto :goto_20

    .line 191
    :cond_4a
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    :cond_4b
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->c1(Ljava/util/List;)V

    .line 193
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    sget-object v6, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->G()Landroidx/compose/ui/semantics/j0;

    move-result-object v7

    invoke-static {v5, v7}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/m;

    if-eqz v5, :cond_51

    .line 194
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v7

    sget-object v8, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/r;->B()Landroidx/compose/ui/semantics/j0;

    move-result-object v9

    invoke-virtual {v7, v9}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v7

    if-eqz v7, :cond_4c

    .line 195
    const-string v7, "android.widget.SeekBar"

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    goto :goto_23

    .line 196
    :cond_4c
    const-string v7, "android.widget.ProgressBar"

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 197
    :goto_23
    sget-object v7, Landroidx/compose/ui/semantics/m;->d:Landroidx/compose/ui/semantics/m$a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    invoke-static {}, Landroidx/compose/ui/semantics/m;->a()Landroidx/compose/ui/semantics/m;

    move-result-object v7

    if-eq v5, v7, :cond_4d

    .line 199
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v7

    invoke-interface {v7}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    .line 200
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v9

    invoke-interface {v9}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    .line 201
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->b()F

    move-result v10

    const/4 v11, 0x1

    .line 202
    invoke-static {v11, v7, v9, v10}, Landroidx/core/view/accessibility/b0$h;->e(IFFF)Landroidx/core/view/accessibility/b0$h;

    move-result-object v7

    .line 203
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->V1(Landroidx/core/view/accessibility/b0$h;)V

    .line 204
    :cond_4d
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v7

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/r;->B()Landroidx/compose/ui/semantics/j0;

    move-result-object v8

    invoke-virtual {v7, v8}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v7

    if-eqz v7, :cond_51

    .line 205
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v7

    if-eqz v7, :cond_51

    .line 206
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->b()F

    move-result v7

    .line 207
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v8

    invoke-interface {v8}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v9

    invoke-interface {v9}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    cmpg-float v10, v8, v9

    if-gez v10, :cond_4e

    move v8, v9

    :cond_4e
    cmpg-float v7, v7, v8

    if-gez v7, :cond_4f

    .line 208
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->r:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 209
    :cond_4f
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->b()F

    move-result v7

    .line 210
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v8

    invoke-interface {v8}, Lkotlin/ranges/ClosedRange;->B()Ljava/lang/Comparable;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/m;->c()Lkotlin/ranges/ClosedFloatingPointRange;

    move-result-object v5

    invoke-interface {v5}, Lkotlin/ranges/ClosedRange;->e()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    cmpl-float v9, v8, v5

    if-lez v9, :cond_50

    move v8, v5

    :cond_50
    cmpl-float v5, v7, v8

    if-lez v5, :cond_51

    .line 211
    sget-object v5, Landroidx/core/view/accessibility/b0$a;->s:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 212
    :cond_51
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 213
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/platform/q$a;->a(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V

    .line 214
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/accessibility/a;->d(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V

    .line 215
    invoke-static {v3, v2}, Landroidx/compose/ui/platform/accessibility/a;->e(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V

    .line 216
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v7

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    move-result-object v8

    invoke-static {v7, v8}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/semantics/p;

    .line 217
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v8

    sget-object v9, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    move-result-object v10

    invoke-static {v8, v10}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/compose/ui/semantics/a;

    const/4 v10, 0x0

    if-eqz v7, :cond_57

    if-eqz v8, :cond_57

    .line 218
    invoke-static {v3}, Landroidx/compose/ui/platform/accessibility/a;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v11

    if-nez v11, :cond_52

    .line 219
    const-string v11, "android.widget.HorizontalScrollView"

    invoke-virtual {v2, v11}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 220
    :cond_52
    invoke-virtual {v7}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    move-result-object v11

    invoke-interface {v11}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    cmpl-float v11, v11, v10

    if-lez v11, :cond_53

    const/4 v11, 0x1

    .line 221
    invoke-virtual {v2, v11}, Landroidx/core/view/accessibility/b0;->Z1(Z)V

    .line 222
    :cond_53
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v11

    if-eqz v11, :cond_57

    .line 223
    invoke-static {v7}, Landroidx/compose/ui/platform/q;->s0(Landroidx/compose/ui/semantics/p;)Z

    move-result v11

    if-eqz v11, :cond_55

    .line 224
    sget-object v11, Landroidx/core/view/accessibility/b0$a;->r:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v11}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 225
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->h(Landroidx/compose/ui/semantics/z;)Z

    move-result v11

    if-nez v11, :cond_54

    .line 226
    sget-object v11, Landroidx/core/view/accessibility/b0$a;->G:Landroidx/core/view/accessibility/b0$a;

    goto :goto_24

    .line 227
    :cond_54
    sget-object v11, Landroidx/core/view/accessibility/b0$a;->E:Landroidx/core/view/accessibility/b0$a;

    .line 228
    :goto_24
    invoke-virtual {v2, v11}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 229
    :cond_55
    invoke-static {v7}, Landroidx/compose/ui/platform/q;->r0(Landroidx/compose/ui/semantics/p;)Z

    move-result v7

    if-eqz v7, :cond_57

    .line 230
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->s:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 231
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->h(Landroidx/compose/ui/semantics/z;)Z

    move-result v7

    if-nez v7, :cond_56

    .line 232
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->E:Landroidx/core/view/accessibility/b0$a;

    goto :goto_25

    .line 233
    :cond_56
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->G:Landroidx/core/view/accessibility/b0$a;

    .line 234
    :goto_25
    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 235
    :cond_57
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v7

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    move-result-object v11

    invoke-static {v7, v11}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/ui/semantics/p;

    if-eqz v7, :cond_5b

    if-eqz v8, :cond_5b

    .line 236
    invoke-static {v3}, Landroidx/compose/ui/platform/accessibility/a;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v8

    if-nez v8, :cond_58

    .line 237
    const-string v8, "android.widget.ScrollView"

    invoke-virtual {v2, v8}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    .line 238
    :cond_58
    invoke-virtual {v7}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    move-result-object v8

    invoke-interface {v8}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    cmpl-float v8, v8, v10

    if-lez v8, :cond_59

    const/4 v11, 0x1

    .line 239
    invoke-virtual {v2, v11}, Landroidx/core/view/accessibility/b0;->Z1(Z)V

    .line 240
    :cond_59
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v8

    if-eqz v8, :cond_5b

    .line 241
    invoke-static {v7}, Landroidx/compose/ui/platform/q;->s0(Landroidx/compose/ui/semantics/p;)Z

    move-result v8

    if-eqz v8, :cond_5a

    .line 242
    sget-object v8, Landroidx/core/view/accessibility/b0$a;->r:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v8}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 243
    sget-object v8, Landroidx/core/view/accessibility/b0$a;->F:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v8}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 244
    :cond_5a
    invoke-static {v7}, Landroidx/compose/ui/platform/q;->r0(Landroidx/compose/ui/semantics/p;)Z

    move-result v7

    if-eqz v7, :cond_5b

    .line 245
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->s:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 246
    sget-object v7, Landroidx/core/view/accessibility/b0$a;->D:Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v2, v7}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    :cond_5b
    const/16 v7, 0x1d

    if-lt v5, v7, :cond_5c

    .line 247
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/platform/q$b;->a(Landroidx/core/view/accessibility/b0;Landroidx/compose/ui/semantics/z;)V

    .line 248
    :cond_5c
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->E()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/CharSequence;

    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->Q1(Ljava/lang/CharSequence;)V

    .line 249
    invoke-static {v3}, Landroidx/compose/ui/platform/r;->b(Landroidx/compose/ui/semantics/z;)Z

    move-result v5

    if-eqz v5, :cond_66

    .line 250
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->g()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_5d

    .line 251
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/high16 v7, 0x40000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 252
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 253
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    :cond_5d
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->b()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_5e

    .line 255
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/high16 v7, 0x80000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 256
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 257
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    :cond_5e
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->f()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/compose/ui/semantics/a;

    if-eqz v5, :cond_5f

    .line 259
    new-instance v6, Landroidx/core/view/accessibility/b0$a;

    const/high16 v7, 0x100000

    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->b()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v6, v7, v5}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    .line 260
    invoke-virtual {v2, v6}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    .line 261
    sget-object v5, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 262
    :cond_5f
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    move-result v5

    if-eqz v5, :cond_66

    .line 263
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v5

    invoke-virtual {v9}, Landroidx/compose/ui/semantics/r;->d()Landroidx/compose/ui/semantics/j0;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroidx/compose/ui/semantics/s;->l(Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    .line 264
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    sget-object v7, Landroidx/compose/ui/platform/q;->L2:Landroidx/collection/m0;

    .line 265
    iget v8, v7, Landroidx/collection/m0;->b:I

    if-ge v6, v8, :cond_65

    .line 266
    new-instance v6, Landroidx/collection/q3;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x1

    invoke-direct {v6, v8, v11, v9}, Landroidx/collection/q3;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 267
    invoke-static {}, Landroidx/collection/y2;->d()Landroidx/collection/m2;

    move-result-object v10

    .line 268
    iget-object v12, v0, Landroidx/compose/ui/platform/q;->s:Landroidx/collection/q3;

    invoke-virtual {v12, v1}, Landroidx/collection/q3;->d(I)Z

    move-result v12

    if-eqz v12, :cond_63

    .line 269
    iget-object v12, v0, Landroidx/compose/ui/platform/q;->s:Landroidx/collection/q3;

    invoke-virtual {v12, v1}, Landroidx/collection/q3;->g(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroidx/collection/m2;

    .line 270
    new-instance v13, Landroidx/collection/y1;

    invoke-direct {v13, v8, v11, v9}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 271
    iget-object v9, v7, Landroidx/collection/m0;->a:[I

    .line 272
    iget v7, v7, Landroidx/collection/m0;->b:I

    move v11, v8

    :goto_26
    if-ge v11, v7, :cond_60

    .line 273
    aget v14, v9, v11

    .line 274
    invoke-virtual {v13, v14}, Landroidx/collection/y1;->b0(I)Z

    add-int/lit8 v11, v11, 0x1

    goto :goto_26

    .line 275
    :cond_60
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 276
    move-object v9, v5

    check-cast v9, Ljava/util/Collection;

    invoke-interface {v9}, Ljava/util/Collection;->size()I

    move-result v9

    move v11, v8

    :goto_27
    if-ge v11, v9, :cond_62

    .line 277
    invoke-interface {v5, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    .line 278
    check-cast v14, Landroidx/compose/ui/semantics/g;

    .line 279
    invoke-static {v12}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v15

    .line 280
    invoke-virtual {v12, v15}, Landroidx/collection/x2;->e(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_61

    .line 281
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v12, v15}, Landroidx/collection/x2;->n(Ljava/lang/Object;)I

    move-result v15

    .line 282
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v15, v8}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 283
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v10, v8, v15}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 284
    invoke-virtual {v13, v15}, Landroidx/collection/y1;->p0(I)Z

    .line 285
    new-instance v8, Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v14}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v14

    invoke-direct {v8, v15, v14}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {v2, v8}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    sget-object v8, Lkotlin/Unit;->a:Lkotlin/Unit;

    goto :goto_28

    .line 286
    :cond_61
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_28
    add-int/lit8 v11, v11, 0x1

    const/4 v8, 0x0

    goto :goto_27

    .line 287
    :cond_62
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v9, 0x0

    :goto_29
    if-ge v9, v5, :cond_64

    .line 288
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    .line 289
    check-cast v8, Landroidx/compose/ui/semantics/g;

    .line 290
    invoke-virtual {v13, v9}, Landroidx/collection/m0;->w(I)I

    move-result v11

    .line 291
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v11, v12}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 292
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12, v11}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 293
    new-instance v12, Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v12, v11, v8}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {v2, v12}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_29

    .line 294
    :cond_63
    move-object v7, v5

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v9, 0x0

    :goto_2a
    if-ge v9, v7, :cond_64

    .line 295
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    .line 296
    check-cast v8, Landroidx/compose/ui/semantics/g;

    .line 297
    sget-object v11, Landroidx/compose/ui/platform/q;->L2:Landroidx/collection/m0;

    invoke-virtual {v11, v9}, Landroidx/collection/m0;->w(I)I

    move-result v11

    .line 298
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v11, v12}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 299
    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12, v11}, Landroidx/collection/m2;->l0(Ljava/lang/Object;I)V

    .line 300
    new-instance v12, Landroidx/core/view/accessibility/b0$a;

    invoke-virtual {v8}, Landroidx/compose/ui/semantics/g;->b()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v12, v11, v8}, Landroidx/core/view/accessibility/b0$a;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {v2, v12}, Landroidx/core/view/accessibility/b0;->b(Landroidx/core/view/accessibility/b0$a;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_2a

    .line 301
    :cond_64
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->r:Landroidx/collection/q3;

    invoke-virtual {v5, v1, v6}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    .line 302
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->s:Landroidx/collection/q3;

    invoke-virtual {v5, v1, v10}, Landroidx/collection/q3;->n(ILjava/lang/Object;)V

    goto :goto_2b

    .line 303
    :cond_65
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 304
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Can\'t have more than "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 305
    iget v3, v7, Landroidx/collection/m0;->b:I

    .line 306
    const-string v4, " custom actions for one widget"

    .line 307
    invoke-static {v2, v3, v4}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 308
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 309
    :cond_66
    :goto_2b
    invoke-static {v3, v4}, Landroidx/compose/ui/platform/r;->i(Landroidx/compose/ui/semantics/z;Landroid/content/res/Resources;)Z

    move-result v4

    invoke-virtual {v2, v4}, Landroidx/core/view/accessibility/b0;->Y1(Z)V

    .line 310
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    const/4 v5, -0x1

    invoke-virtual {v4, v1, v5}, Landroidx/collection/h0;->r(II)I

    move-result v4

    if-eq v4, v5, :cond_68

    .line 311
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    move-result-object v5

    invoke-static {v5, v4}, Landroidx/compose/ui/platform/t4;->d(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;

    move-result-object v5

    if-eqz v5, :cond_67

    .line 312
    invoke-virtual {v2, v5}, Landroidx/core/view/accessibility/b0;->n2(Landroid/view/View;)V

    goto :goto_2c

    .line 313
    :cond_67
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v2, v5, v4}, Landroidx/core/view/accessibility/b0;->o2(Landroid/view/View;I)V

    .line 314
    :goto_2c
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->D:Ljava/lang/String;

    const/4 v9, 0x0

    .line 315
    invoke-direct {v0, v1, v2, v4, v9}, Landroidx/compose/ui/platform/q;->s(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 316
    :cond_68
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    const/4 v5, -0x1

    invoke-virtual {v4, v1, v5}, Landroidx/collection/h0;->r(II)I

    move-result v4

    if-eq v4, v5, :cond_69

    .line 317
    iget-object v5, v0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    move-result-object v5

    invoke-static {v5, v4}, Landroidx/compose/ui/platform/t4;->d(Landroidx/compose/ui/platform/AndroidViewsHandler;I)Landroid/view/View;

    move-result-object v4

    if-eqz v4, :cond_69

    .line 318
    invoke-virtual {v2, v4}, Landroidx/core/view/accessibility/b0;->l2(Landroid/view/View;)V

    .line 319
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->E:Ljava/lang/String;

    const/4 v9, 0x0

    .line 320
    invoke-direct {v0, v1, v2, v4, v9}, Landroidx/compose/ui/platform/q;->s(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 321
    :cond_69
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    move-result-object v1

    .line 322
    sget-object v3, Landroidx/compose/ui/semantics/g0;->a:Landroidx/compose/ui/semantics/g0;

    invoke-virtual {v3}, Landroidx/compose/ui/semantics/g0;->a()Landroidx/compose/ui/semantics/j0;

    move-result-object v3

    invoke-static {v1, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_6a

    .line 323
    invoke-virtual {v2, v1}, Landroidx/core/view/accessibility/b0;->k1(Ljava/lang/CharSequence;)V

    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    :cond_6a
    return-void
.end method

.method public static final synthetic r(Landroidx/compose/ui/platform/q;Landroidx/core/view/accessibility/b0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->n:Landroidx/core/view/accessibility/b0;

    .line 3
    return-void
.end method

.method private static final r0(Landroidx/compose/ui/semantics/p;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    cmpl-float v0, v0, v1

    .line 18
    if-lez v0, :cond_0

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 26
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Number;

    .line 36
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 39
    move-result v0

    .line 40
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/Number;

    .line 50
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 53
    move-result v1

    .line 54
    cmpg-float v0, v0, v1

    .line 56
    if-gez v0, :cond_2

    .line 58
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_2

    .line 64
    :cond_1
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    :cond_2
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method private final s(ILandroidx/core/view/accessibility/b0;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    invoke-direct {v0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 14
    move-result-object v5

    .line 15
    invoke-virtual {v5, v1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 18
    move-result-object v5

    .line 19
    check-cast v5, Landroidx/compose/ui/semantics/b0;

    .line 21
    if-eqz v5, :cond_18

    .line 23
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 26
    move-result-object v5

    .line 27
    if-nez v5, :cond_0

    .line 29
    goto/16 :goto_7

    .line 31
    :cond_0
    invoke-direct {v0, v5}, Landroidx/compose/ui/platform/q;->U(Landroidx/compose/ui/semantics/z;)Ljava/lang/String;

    .line 34
    move-result-object v6

    .line 35
    iget-object v7, v0, Landroidx/compose/ui/platform/q;->D:Ljava/lang/String;

    .line 37
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v7

    .line 41
    const/4 v8, -0x1

    .line 42
    if-eqz v7, :cond_1

    .line 44
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    .line 46
    invoke-virtual {v4, v1, v8}, Landroidx/collection/h0;->r(II)I

    .line 49
    move-result v1

    .line 50
    if-eq v1, v8, :cond_18

    .line 52
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 59
    return-void

    .line 60
    :cond_1
    iget-object v7, v0, Landroidx/compose/ui/platform/q;->E:Ljava/lang/String;

    .line 62
    invoke-static {v3, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_2

    .line 68
    iget-object v4, v0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    .line 70
    invoke-virtual {v4, v1, v8}, Landroidx/collection/h0;->r(II)I

    .line 73
    move-result v1

    .line 74
    if-eq v1, v8, :cond_18

    .line 76
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2, v3, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 83
    return-void

    .line 84
    :cond_2
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 87
    move-result-object v1

    .line 88
    sget-object v7, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 90
    invoke-virtual {v7}, Landroidx/compose/ui/semantics/r;->i()Landroidx/compose/ui/semantics/j0;

    .line 93
    move-result-object v7

    .line 94
    invoke-virtual {v1, v7}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 97
    move-result v1

    .line 98
    const/4 v7, 0x0

    .line 99
    if-eqz v1, :cond_9

    .line 101
    if-eqz v4, :cond_9

    .line 103
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    .line 105
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_9

    .line 111
    const-string v1, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"

    .line 113
    invoke-virtual {v4, v1, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 116
    move-result v1

    .line 117
    const-string v9, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"

    .line 119
    invoke-virtual {v4, v9, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 122
    move-result v4

    .line 123
    if-lez v4, :cond_8

    .line 125
    if-ltz v1, :cond_8

    .line 127
    if-eqz v6, :cond_3

    .line 129
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 132
    move-result v6

    .line 133
    goto :goto_0

    .line 134
    :cond_3
    const v6, 0x7fffffff

    .line 137
    :goto_0
    if-lt v1, v6, :cond_4

    .line 139
    goto :goto_3

    .line 140
    :cond_4
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 143
    move-result-object v6

    .line 144
    invoke-static {v6}, Landroidx/compose/ui/platform/t4;->c(Landroidx/compose/ui/semantics/s;)Landroidx/compose/ui/text/m4;

    .line 147
    move-result-object v6

    .line 148
    if-nez v6, :cond_5

    .line 150
    goto/16 :goto_7

    .line 152
    :cond_5
    new-instance v8, Ljava/util/ArrayList;

    .line 154
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 157
    move v9, v7

    .line 158
    :goto_1
    if-ge v9, v4, :cond_7

    .line 160
    add-int v10, v1, v9

    .line 162
    invoke-virtual {v6}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 165
    move-result-object v11

    .line 166
    invoke-virtual {v11}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 169
    move-result-object v11

    .line 170
    invoke-virtual {v11}, Landroidx/compose/ui/text/f;->length()I

    .line 173
    move-result v11

    .line 174
    if-lt v10, v11, :cond_6

    .line 176
    const/4 v10, 0x0

    .line 177
    invoke-interface {v8, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 180
    goto :goto_2

    .line 181
    :cond_6
    invoke-virtual {v6, v10}, Landroidx/compose/ui/text/m4;->d(I)Lo0/j;

    .line 184
    move-result-object v10

    .line 185
    invoke-direct {v0, v5, v10}, Landroidx/compose/ui/platform/q;->d1(Landroidx/compose/ui/semantics/z;Lo0/j;)Landroid/graphics/RectF;

    .line 188
    move-result-object v10

    .line 189
    invoke-interface {v8, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 192
    :goto_2
    add-int/lit8 v9, v9, 0x1

    .line 194
    goto :goto_1

    .line 195
    :cond_7
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 198
    move-result-object v1

    .line 199
    new-array v2, v7, [Landroid/graphics/RectF;

    .line 201
    invoke-interface {v8, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 204
    move-result-object v2

    .line 205
    check-cast v2, [Landroid/os/Parcelable;

    .line 207
    invoke-virtual {v1, v3, v2}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    .line 210
    :cond_8
    :goto_3
    return-void

    .line 211
    :cond_9
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 214
    move-result-object v1

    .line 215
    sget-object v6, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 217
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->M()Landroidx/compose/ui/semantics/j0;

    .line 220
    move-result-object v8

    .line 221
    invoke-virtual {v1, v8}, Landroidx/compose/ui/semantics/s;->e(Landroidx/compose/ui/semantics/j0;)Z

    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_a

    .line 227
    if-eqz v4, :cond_a

    .line 229
    const-string v1, "androidx.compose.ui.semantics.testTag"

    .line 231
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_a

    .line 237
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 240
    move-result-object v1

    .line 241
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->M()Landroidx/compose/ui/semantics/j0;

    .line 244
    move-result-object v4

    .line 245
    invoke-static {v1, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 248
    move-result-object v1

    .line 249
    check-cast v1, Ljava/lang/String;

    .line 251
    if-eqz v1, :cond_18

    .line 253
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 256
    move-result-object v2

    .line 257
    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 260
    return-void

    .line 261
    :cond_a
    const-string v1, "androidx.compose.ui.semantics.id"

    .line 263
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    move-result v1

    .line 267
    if-eqz v1, :cond_b

    .line 269
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->s()I

    .line 276
    move-result v2

    .line 277
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 280
    return-void

    .line 281
    :cond_b
    const-string v1, "androidx.compose.ui.semantics.shapeType"

    .line 283
    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 286
    move-result v4

    .line 287
    const/4 v8, 0x2

    .line 288
    const-string v9, "androidx.compose.ui.semantics.shapeRegion"

    .line 290
    const-string v10, "androidx.compose.ui.semantics.shapeCorners"

    .line 292
    const-string v11, "androidx.compose.ui.semantics.shapeRect"

    .line 294
    if-eqz v4, :cond_f

    .line 296
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 299
    move-result-object v3

    .line 300
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->K()Landroidx/compose/ui/semantics/j0;

    .line 303
    move-result-object v4

    .line 304
    invoke-static {v3, v4}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 307
    move-result-object v3

    .line 308
    check-cast v3, Landroidx/compose/ui/graphics/j5;

    .line 310
    if-eqz v3, :cond_18

    .line 312
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/q;->J(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;

    .line 315
    move-result-object v4

    .line 316
    invoke-direct {v0, v5, v4, v3}, Landroidx/compose/ui/platform/q;->a0(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;

    .line 319
    move-result-object v4

    .line 320
    invoke-virtual {v4}, Lo0/j;->z()J

    .line 323
    move-result-wide v12

    .line 324
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 327
    move-result-object v5

    .line 328
    check-cast v5, Landroidx/compose/ui/node/l0;

    .line 330
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 333
    move-result-object v5

    .line 334
    invoke-direct {v0, v3, v12, v13, v5}, Landroidx/compose/ui/platform/q;->C(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;

    .line 337
    move-result-object v3

    .line 338
    instance-of v5, v3, Landroidx/compose/ui/graphics/y3$b;

    .line 340
    if-eqz v5, :cond_c

    .line 342
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 345
    move-result-object v5

    .line 346
    invoke-virtual {v5, v1, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 349
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 352
    move-result-object v1

    .line 353
    invoke-virtual {v4}, Lo0/j;->t()F

    .line 356
    move-result v2

    .line 357
    invoke-virtual {v4}, Lo0/j;->B()F

    .line 360
    move-result v4

    .line 361
    invoke-direct {v0, v3, v2, v4}, Landroidx/compose/ui/platform/q;->W0(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;

    .line 364
    move-result-object v2

    .line 365
    invoke-virtual {v1, v11, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 368
    return-void

    .line 369
    :cond_c
    instance-of v5, v3, Landroidx/compose/ui/graphics/y3$c;

    .line 371
    if-eqz v5, :cond_d

    .line 373
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 376
    move-result-object v5

    .line 377
    const/4 v6, 0x1

    .line 378
    invoke-virtual {v5, v1, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 381
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 384
    move-result-object v1

    .line 385
    invoke-virtual {v4}, Lo0/j;->t()F

    .line 388
    move-result v5

    .line 389
    invoke-virtual {v4}, Lo0/j;->B()F

    .line 392
    move-result v4

    .line 393
    invoke-direct {v0, v3, v5, v4}, Landroidx/compose/ui/platform/q;->W0(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;

    .line 396
    move-result-object v4

    .line 397
    invoke-virtual {v1, v11, v4}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 400
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 403
    move-result-object v1

    .line 404
    invoke-direct {v0, v3}, Landroidx/compose/ui/platform/q;->b1(Landroidx/compose/ui/graphics/y3;)[F

    .line 407
    move-result-object v2

    .line 408
    invoke-virtual {v1, v10, v2}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 411
    return-void

    .line 412
    :cond_d
    instance-of v5, v3, Landroidx/compose/ui/graphics/y3$a;

    .line 414
    if-eqz v5, :cond_e

    .line 416
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 419
    move-result-object v5

    .line 420
    invoke-virtual {v5, v1, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 423
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v4}, Lo0/j;->t()F

    .line 430
    move-result v2

    .line 431
    invoke-virtual {v4}, Lo0/j;->B()F

    .line 434
    move-result v4

    .line 435
    invoke-direct {v0, v3, v2, v4}, Landroidx/compose/ui/platform/q;->c1(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Region;

    .line 438
    move-result-object v2

    .line 439
    invoke-virtual {v1, v9, v2}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 442
    return-void

    .line 443
    :cond_e
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    .line 445
    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 448
    throw v1

    .line 449
    :cond_f
    invoke-static {v3, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 452
    move-result v1

    .line 453
    if-eqz v1, :cond_10

    .line 455
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 458
    move-result-object v1

    .line 459
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->K()Landroidx/compose/ui/semantics/j0;

    .line 462
    move-result-object v3

    .line 463
    invoke-static {v1, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 466
    move-result-object v1

    .line 467
    check-cast v1, Landroidx/compose/ui/graphics/j5;

    .line 469
    if-eqz v1, :cond_18

    .line 471
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/q;->J(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;

    .line 474
    move-result-object v3

    .line 475
    invoke-direct {v0, v5, v3, v1}, Landroidx/compose/ui/platform/q;->a0(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;

    .line 478
    move-result-object v3

    .line 479
    invoke-virtual {v3}, Lo0/j;->z()J

    .line 482
    move-result-wide v6

    .line 483
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 486
    move-result-object v4

    .line 487
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 489
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 492
    move-result-object v4

    .line 493
    invoke-direct {v0, v1, v6, v7, v4}, Landroidx/compose/ui/platform/q;->C(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;

    .line 496
    move-result-object v1

    .line 497
    invoke-virtual {v3}, Lo0/j;->t()F

    .line 500
    move-result v4

    .line 501
    invoke-virtual {v3}, Lo0/j;->B()F

    .line 504
    move-result v3

    .line 505
    invoke-direct {v0, v1, v4, v3}, Landroidx/compose/ui/platform/q;->W0(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Rect;

    .line 508
    move-result-object v1

    .line 509
    if-eqz v1, :cond_18

    .line 511
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 514
    move-result-object v2

    .line 515
    invoke-virtual {v2, v11, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 518
    return-void

    .line 519
    :cond_10
    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 522
    move-result v1

    .line 523
    if-eqz v1, :cond_11

    .line 525
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 528
    move-result-object v1

    .line 529
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->K()Landroidx/compose/ui/semantics/j0;

    .line 532
    move-result-object v3

    .line 533
    invoke-static {v1, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 536
    move-result-object v1

    .line 537
    check-cast v1, Landroidx/compose/ui/graphics/j5;

    .line 539
    if-eqz v1, :cond_18

    .line 541
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/q;->J(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;

    .line 544
    move-result-object v3

    .line 545
    invoke-direct {v0, v5, v3, v1}, Landroidx/compose/ui/platform/q;->a0(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;

    .line 548
    move-result-object v3

    .line 549
    invoke-virtual {v3}, Lo0/j;->z()J

    .line 552
    move-result-wide v3

    .line 553
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 556
    move-result-object v5

    .line 557
    check-cast v5, Landroidx/compose/ui/node/l0;

    .line 559
    invoke-virtual {v5}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 562
    move-result-object v5

    .line 563
    invoke-direct {v0, v1, v3, v4, v5}, Landroidx/compose/ui/platform/q;->C(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;

    .line 566
    move-result-object v1

    .line 567
    invoke-direct {v0, v1}, Landroidx/compose/ui/platform/q;->b1(Landroidx/compose/ui/graphics/y3;)[F

    .line 570
    move-result-object v1

    .line 571
    if-eqz v1, :cond_18

    .line 573
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 576
    move-result-object v2

    .line 577
    invoke-virtual {v2, v10, v1}, Landroid/os/Bundle;->putFloatArray(Ljava/lang/String;[F)V

    .line 580
    return-void

    .line 581
    :cond_11
    invoke-static {v3, v9}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 584
    move-result v1

    .line 585
    if-eqz v1, :cond_12

    .line 587
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 590
    move-result-object v1

    .line 591
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/f0;->K()Landroidx/compose/ui/semantics/j0;

    .line 594
    move-result-object v3

    .line 595
    invoke-static {v1, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 598
    move-result-object v1

    .line 599
    check-cast v1, Landroidx/compose/ui/graphics/j5;

    .line 601
    if-eqz v1, :cond_18

    .line 603
    invoke-direct {v0, v2}, Landroidx/compose/ui/platform/q;->J(Landroidx/core/view/accessibility/b0;)Landroid/graphics/Rect;

    .line 606
    move-result-object v3

    .line 607
    invoke-direct {v0, v5, v3, v1}, Landroidx/compose/ui/platform/q;->a0(Landroidx/compose/ui/semantics/z;Landroid/graphics/Rect;Landroidx/compose/ui/graphics/j5;)Lo0/j;

    .line 610
    move-result-object v3

    .line 611
    invoke-virtual {v3}, Lo0/j;->z()J

    .line 614
    move-result-wide v6

    .line 615
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 618
    move-result-object v4

    .line 619
    check-cast v4, Landroidx/compose/ui/node/l0;

    .line 621
    invoke-virtual {v4}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 624
    move-result-object v4

    .line 625
    invoke-direct {v0, v1, v6, v7, v4}, Landroidx/compose/ui/platform/q;->C(Landroidx/compose/ui/graphics/j5;JLandroidx/compose/ui/unit/x;)Landroidx/compose/ui/graphics/y3;

    .line 628
    move-result-object v1

    .line 629
    invoke-virtual {v3}, Lo0/j;->t()F

    .line 632
    move-result v4

    .line 633
    invoke-virtual {v3}, Lo0/j;->B()F

    .line 636
    move-result v3

    .line 637
    invoke-direct {v0, v1, v4, v3}, Landroidx/compose/ui/platform/q;->c1(Landroidx/compose/ui/graphics/y3;FF)Landroid/graphics/Region;

    .line 640
    move-result-object v1

    .line 641
    if-eqz v1, :cond_18

    .line 643
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 646
    move-result-object v2

    .line 647
    invoke-virtual {v2, v9, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 650
    return-void

    .line 651
    :cond_12
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 654
    move-result-object v1

    .line 655
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/s;->m()Landroidx/collection/j3;

    .line 658
    move-result-object v1

    .line 659
    if-eqz v1, :cond_18

    .line 661
    iget-object v4, v1, Landroidx/collection/j3;->b:[Ljava/lang/Object;

    .line 663
    iget-object v1, v1, Landroidx/collection/j3;->a:[J

    .line 665
    array-length v6, v1

    .line 666
    sub-int/2addr v6, v8

    .line 667
    if-ltz v6, :cond_18

    .line 669
    move v8, v7

    .line 670
    :goto_4
    aget-wide v9, v1, v8

    .line 672
    not-long v11, v9

    .line 673
    const/4 v13, 0x7

    .line 674
    shl-long/2addr v11, v13

    .line 675
    and-long/2addr v11, v9

    .line 676
    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 681
    and-long/2addr v11, v13

    .line 682
    cmp-long v11, v11, v13

    .line 684
    if-eqz v11, :cond_17

    .line 686
    sub-int v11, v8, v6

    .line 688
    not-int v11, v11

    .line 689
    ushr-int/lit8 v11, v11, 0x1f

    .line 691
    const/16 v12, 0x8

    .line 693
    rsub-int/lit8 v11, v11, 0x8

    .line 695
    move v13, v7

    .line 696
    :goto_5
    if-ge v13, v11, :cond_16

    .line 698
    const-wide/16 v14, 0xff

    .line 700
    and-long/2addr v14, v9

    .line 701
    const-wide/16 v16, 0x80

    .line 703
    cmp-long v14, v14, v16

    .line 705
    if-gez v14, :cond_15

    .line 707
    shl-int/lit8 v14, v8, 0x3

    .line 709
    add-int/2addr v14, v13

    .line 710
    aget-object v14, v4, v14

    .line 712
    check-cast v14, Landroidx/compose/ui/semantics/j0;

    .line 714
    invoke-virtual {v14}, Landroidx/compose/ui/semantics/j0;->a()Ljava/lang/String;

    .line 717
    move-result-object v15

    .line 718
    invoke-static {v15, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 721
    move-result v16

    .line 722
    if-eqz v16, :cond_15

    .line 724
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 727
    move-result-object v7

    .line 728
    invoke-static {v7, v14}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 731
    move-result-object v7

    .line 732
    instance-of v14, v7, Ljava/io/Serializable;

    .line 734
    if-eqz v14, :cond_13

    .line 736
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 739
    move-result-object v14

    .line 740
    check-cast v7, Ljava/io/Serializable;

    .line 742
    invoke-virtual {v14, v15, v7}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 745
    goto :goto_6

    .line 746
    :cond_13
    instance-of v14, v7, Landroid/os/Parcelable;

    .line 748
    if-eqz v14, :cond_14

    .line 750
    invoke-virtual {v2}, Landroidx/core/view/accessibility/b0;->H()Landroid/os/Bundle;

    .line 753
    move-result-object v14

    .line 754
    check-cast v7, Landroid/os/Parcelable;

    .line 756
    invoke-virtual {v14, v15, v7}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 759
    goto :goto_6

    .line 760
    :cond_14
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 762
    const-string v2, "Accessibility extra values must be either Serializable or Parcelable."

    .line 764
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 767
    throw v1

    .line 768
    :cond_15
    :goto_6
    shr-long/2addr v9, v12

    .line 769
    add-int/lit8 v13, v13, 0x1

    .line 771
    const/4 v7, 0x0

    .line 772
    goto :goto_5

    .line 773
    :cond_16
    if-ne v11, v12, :cond_18

    .line 775
    :cond_17
    if-eq v8, v6, :cond_18

    .line 777
    add-int/lit8 v8, v8, 0x1

    .line 779
    const/4 v7, 0x0

    .line 780
    goto :goto_4

    .line 781
    :cond_18
    :goto_7
    return-void
.end method

.method private static final s0(Landroidx/compose/ui/semantics/p;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Number;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Number;

    .line 25
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 28
    move-result v1

    .line 29
    cmpg-float v0, v0, v1

    .line 31
    if-gez v0, :cond_0

    .line 33
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 39
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 42
    move-result-object v0

    .line 43
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/lang/Number;

    .line 49
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 52
    move-result v0

    .line 53
    const/4 v1, 0x0

    .line 54
    cmpl-float v0, v0, v1

    .line 56
    if-lez v0, :cond_2

    .line 58
    invoke-virtual {p0}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_2

    .line 64
    :cond_1
    const/4 p0, 0x1

    .line 65
    return p0

    .line 66
    :cond_2
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method private final t(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lo0/g;->c()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p3, p4, v0, v1}, Lo0/g;->l(JJ)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return-wide p3

    .line 17
    :cond_0
    const/16 v0, 0x20

    .line 19
    shr-long v1, p3, v0

    .line 21
    long-to-int v1, v1

    .line 22
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    move-result v1

    .line 26
    const-wide v2, 0xffffffffL

    .line 31
    and-long/2addr p3, v2

    .line 32
    long-to-int p3, p3

    .line 33
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result p3

    .line 37
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 40
    move-result-object p4

    .line 41
    sget-object v4, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 43
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 46
    move-result-object v5

    .line 47
    invoke-static {p4, v5}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 50
    move-result-object p4

    .line 51
    check-cast p4, Landroidx/compose/ui/semantics/p;

    .line 53
    const/4 v5, 0x1

    .line 54
    if-eqz p4, :cond_1

    .line 56
    invoke-virtual {p4}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 59
    move-result p4

    .line 60
    if-ne p4, v5, :cond_1

    .line 62
    neg-float v1, v1

    .line 63
    :cond_1
    invoke-static {p1}, Landroidx/compose/ui/platform/r;->h(Landroidx/compose/ui/semantics/z;)Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_2

    .line 69
    neg-float v1, v1

    .line 70
    :cond_2
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {v4}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 77
    move-result-object p2

    .line 78
    invoke-static {p1, p2}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Landroidx/compose/ui/semantics/p;

    .line 84
    if-eqz p1, :cond_3

    .line 86
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 89
    move-result p1

    .line 90
    if-ne p1, v5, :cond_3

    .line 92
    neg-float p3, p3

    .line 93
    :cond_3
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    move-result p1

    .line 97
    int-to-long p1, p1

    .line 98
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 101
    move-result p3

    .line 102
    int-to-long p3, p3

    .line 103
    shl-long/2addr p1, v0

    .line 104
    and-long/2addr p3, v2

    .line 105
    or-long/2addr p1, p3

    .line 106
    return-wide p1
.end method

.method private final t0(ILjava/util/List;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/compose/ui/platform/r4;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2, p1}, Landroidx/compose/ui/platform/t4;->a(Ljava/util/List;I)Landroidx/compose/ui/platform/r4;

    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-instance v0, Landroidx/compose/ui/platform/r4;

    .line 11
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move v1, p1

    .line 18
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/platform/r4;-><init>(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/ui/semantics/p;Landroidx/compose/ui/semantics/p;)V

    .line 21
    const/4 p1, 0x1

    .line 22
    move-object p2, v0

    .line 23
    :goto_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->Q:Ljava/util/List;

    .line 25
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    return p1
.end method

.method private final u(Landroidx/compose/ui/semantics/b0;)Landroid/graphics/Rect;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/b0;->a()Landroidx/compose/ui/unit/t;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 18
    move-result v2

    .line 19
    int-to-float v2, v2

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 23
    move-result p1

    .line 24
    int-to-float p1, p1

    .line 25
    invoke-direct {p0, v0, v1, v2, p1}, Landroidx/compose/ui/platform/q;->Z0(FFFF)Landroid/graphics/Rect;

    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method private final u0(I)Z
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->i0()Z

    .line 4
    move-result v1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    invoke-direct/range {p0 .. p1}, Landroidx/compose/ui/platform/q;->e0(I)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_2

    .line 15
    iget v1, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 17
    const/high16 v2, -0x80000000

    .line 19
    if-eq v1, v2, :cond_1

    .line 21
    const/16 v5, 0xc

    .line 23
    const/4 v6, 0x0

    .line 24
    const/high16 v2, 0x10000

    .line 26
    const/4 v3, 0x0

    .line 27
    const/4 v4, 0x0

    .line 28
    move-object v0, p0

    .line 29
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 32
    :cond_1
    iput p1, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 34
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 36
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 39
    const/16 v5, 0xc

    .line 41
    const/4 v6, 0x0

    .line 42
    const v2, 0x8000

    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    move-object v0, p0

    .line 48
    move v1, p1

    .line 49
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 52
    const/4 v0, 0x1

    .line 53
    return v0

    .line 54
    :cond_2
    return v2
.end method

.method private final v0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 4
    return-void
.end method

.method private final w0(Landroidx/compose/ui/platform/r4;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/platform/r4;->E3()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->B()Landroidx/compose/ui/node/b2;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->X:Lkotlin/jvm/functions/Function1;

    .line 16
    new-instance v2, Landroidx/compose/ui/platform/q$j;

    .line 18
    invoke-direct {v2, p1, p0}, Landroidx/compose/ui/platform/q$j;-><init>(Landroidx/compose/ui/platform/r4;Landroidx/compose/ui/platform/q;)V

    .line 21
    invoke-static {v0}, Landroidx/compose/ui/node/b2;->a(Landroidx/compose/ui/node/b2;)Landroidx/compose/runtime/snapshots/q0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p1, v1, v2}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 28
    return-void
.end method

.method private final x(Landroidx/collection/q0;ZIJ)Z
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;ZIJ)Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move/from16 v1, p2

    .line 5
    move/from16 v2, p3

    .line 7
    move-wide/from16 v3, p4

    .line 9
    sget-object v5, Lo0/g;->b:Lo0/g$a;

    .line 11
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Lo0/g;->b()J

    .line 17
    move-result-wide v5

    .line 18
    invoke-static {v3, v4, v5, v6}, Lo0/g;->l(JJ)Z

    .line 21
    move-result v5

    .line 22
    if-nez v5, :cond_e

    .line 24
    const-wide v7, 0x7fffffff7fffffffL

    .line 29
    and-long/2addr v7, v3

    .line 30
    const-wide v9, 0x7fffff007fffffL

    .line 35
    add-long/2addr v7, v9

    .line 36
    const-wide v9, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 41
    and-long/2addr v7, v9

    .line 42
    const-wide/16 v9, 0x0

    .line 44
    cmp-long v5, v7, v9

    .line 46
    if-nez v5, :cond_e

    .line 48
    const/4 v5, 0x1

    .line 49
    if-ne v1, v5, :cond_0

    .line 51
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 53
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->U()Landroidx/compose/ui/semantics/j0;

    .line 56
    move-result-object v1

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    if-nez v1, :cond_d

    .line 60
    sget-object v1, Landroidx/compose/ui/semantics/f0;->a:Landroidx/compose/ui/semantics/f0;

    .line 62
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/f0;->m()Landroidx/compose/ui/semantics/j0;

    .line 65
    move-result-object v1

    .line 66
    :goto_0
    iget-object v7, v0, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 68
    iget-object v0, v0, Landroidx/collection/q0;->a:[J

    .line 70
    array-length v8, v0

    .line 71
    add-int/lit8 v8, v8, -0x2

    .line 73
    if-ltz v8, :cond_c

    .line 75
    const/4 v9, 0x0

    .line 76
    const/4 v10, 0x0

    .line 77
    :goto_1
    aget-wide v11, v0, v9

    .line 79
    not-long v13, v11

    .line 80
    const/4 v15, 0x7

    .line 81
    shl-long/2addr v13, v15

    .line 82
    and-long/2addr v13, v11

    .line 83
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 88
    and-long/2addr v13, v15

    .line 89
    cmp-long v13, v13, v15

    .line 91
    if-eqz v13, :cond_a

    .line 93
    sub-int v13, v9, v8

    .line 95
    not-int v13, v13

    .line 96
    ushr-int/lit8 v13, v13, 0x1f

    .line 98
    const/16 v14, 0x8

    .line 100
    rsub-int/lit8 v13, v13, 0x8

    .line 102
    const/4 v15, 0x0

    .line 103
    :goto_2
    if-ge v15, v13, :cond_8

    .line 105
    const-wide/16 v16, 0xff

    .line 107
    and-long v16, v11, v16

    .line 109
    const-wide/16 v18, 0x80

    .line 111
    cmp-long v16, v16, v18

    .line 113
    if-gez v16, :cond_6

    .line 115
    shl-int/lit8 v16, v9, 0x3

    .line 117
    add-int v16, v16, v15

    .line 119
    aget-object v16, v7, v16

    .line 121
    check-cast v16, Landroidx/compose/ui/semantics/b0;

    .line 123
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/b0;->a()Landroidx/compose/ui/unit/t;

    .line 126
    move-result-object v17

    .line 127
    invoke-static/range {v17 .. v17}, Landroidx/compose/ui/unit/u;->f(Landroidx/compose/ui/unit/t;)Lo0/j;

    .line 130
    move-result-object v5

    .line 131
    invoke-virtual {v5, v3, v4}, Lo0/j;->f(J)Z

    .line 134
    move-result v5

    .line 135
    if-nez v5, :cond_1

    .line 137
    goto :goto_5

    .line 138
    :cond_1
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/semantics/b0;->b()Landroidx/compose/ui/semantics/z;

    .line 141
    move-result-object v5

    .line 142
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 145
    move-result-object v5

    .line 146
    invoke-static {v5, v1}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 149
    move-result-object v5

    .line 150
    check-cast v5, Landroidx/compose/ui/semantics/p;

    .line 152
    if-nez v5, :cond_2

    .line 154
    goto :goto_5

    .line 155
    :cond_2
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 158
    move-result v16

    .line 159
    if-eqz v16, :cond_3

    .line 161
    const/16 v16, 0x0

    .line 163
    neg-int v6, v2

    .line 164
    goto :goto_3

    .line 165
    :cond_3
    const/16 v16, 0x0

    .line 167
    move v6, v2

    .line 168
    :goto_3
    if-nez v2, :cond_4

    .line 170
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->b()Z

    .line 173
    move-result v17

    .line 174
    if-eqz v17, :cond_4

    .line 176
    const/4 v6, -0x1

    .line 177
    :cond_4
    if-gez v6, :cond_5

    .line 179
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 182
    move-result-object v5

    .line 183
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 186
    move-result-object v5

    .line 187
    check-cast v5, Ljava/lang/Number;

    .line 189
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 192
    move-result v5

    .line 193
    const/4 v6, 0x0

    .line 194
    cmpl-float v5, v5, v6

    .line 196
    if-lez v5, :cond_7

    .line 198
    :goto_4
    const/4 v10, 0x1

    .line 199
    goto :goto_6

    .line 200
    :cond_5
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->c()Lkotlin/jvm/functions/Function0;

    .line 203
    move-result-object v6

    .line 204
    invoke-interface {v6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 207
    move-result-object v6

    .line 208
    check-cast v6, Ljava/lang/Number;

    .line 210
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 213
    move-result v6

    .line 214
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/p;->a()Lkotlin/jvm/functions/Function0;

    .line 217
    move-result-object v5

    .line 218
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 221
    move-result-object v5

    .line 222
    check-cast v5, Ljava/lang/Number;

    .line 224
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 227
    move-result v5

    .line 228
    cmpg-float v5, v6, v5

    .line 230
    if-gez v5, :cond_7

    .line 232
    goto :goto_4

    .line 233
    :cond_6
    :goto_5
    const/16 v16, 0x0

    .line 235
    :cond_7
    :goto_6
    shr-long/2addr v11, v14

    .line 236
    add-int/lit8 v15, v15, 0x1

    .line 238
    const/4 v5, 0x1

    .line 239
    goto/16 :goto_2

    .line 241
    :cond_8
    const/16 v16, 0x0

    .line 243
    if-ne v13, v14, :cond_9

    .line 245
    goto :goto_7

    .line 246
    :cond_9
    return v10

    .line 247
    :cond_a
    const/16 v16, 0x0

    .line 249
    :goto_7
    if-eq v9, v8, :cond_b

    .line 251
    add-int/lit8 v9, v9, 0x1

    .line 253
    const/4 v5, 0x1

    .line 254
    goto/16 :goto_1

    .line 256
    :cond_b
    return v10

    .line 257
    :cond_c
    const/16 v16, 0x0

    .line 259
    return v16

    .line 260
    :cond_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 262
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 265
    throw v0

    .line 266
    :cond_e
    const/16 v16, 0x0

    .line 268
    return v16
.end method

.method private final x0(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroidx/compose/ui/node/l0;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->a(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p2}, Landroidx/compose/ui/semantics/z;->t()Landroidx/compose/ui/layout/q0;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/compose/ui/node/l0;

    .line 21
    invoke-virtual {p2}, Landroidx/compose/ui/node/l0;->X()Landroidx/compose/ui/layout/j0;

    .line 24
    move-result-object p2

    .line 25
    check-cast p2, Landroidx/compose/ui/node/m1;

    .line 27
    invoke-virtual {p2}, Landroidx/compose/ui/node/m1;->h0()Landroidx/compose/ui/layout/j0;

    .line 30
    move-result-object p2

    .line 31
    if-eqz p2, :cond_0

    .line 33
    invoke-static {p2}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 36
    move-result-wide v1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 40
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    invoke-static {}, Lo0/g;->c()J

    .line 46
    move-result-wide v1

    .line 47
    :goto_0
    invoke-virtual {v0, v1, v2}, Lo0/j;->T(J)Lo0/j;

    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->y()J

    .line 54
    move-result-wide v0

    .line 55
    invoke-static {v0, v1, p3, p4}, Lo0/g;->w(JJ)J

    .line 58
    move-result-wide p3

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->D()J

    .line 62
    move-result-wide v0

    .line 63
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 66
    move-result-wide v0

    .line 67
    invoke-static {p3, p4, v0, v1}, Lo0/k;->c(JJ)Lo0/j;

    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 74
    move-result p3

    .line 75
    invoke-virtual {p2}, Lo0/j;->t()F

    .line 78
    move-result p4

    .line 79
    sub-float/2addr p3, p4

    .line 80
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 83
    move-result p4

    .line 84
    invoke-virtual {p2}, Lo0/j;->x()F

    .line 87
    move-result v0

    .line 88
    sub-float/2addr p4, v0

    .line 89
    invoke-static {p3, p4}, Landroidx/compose/ui/platform/q;->y0(FF)F

    .line 92
    move-result p3

    .line 93
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 96
    move-result p4

    .line 97
    invoke-virtual {p2}, Lo0/j;->B()F

    .line 100
    move-result v0

    .line 101
    sub-float/2addr p4, v0

    .line 102
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 105
    move-result p1

    .line 106
    invoke-virtual {p2}, Lo0/j;->j()F

    .line 109
    move-result p2

    .line 110
    sub-float/2addr p1, p2

    .line 111
    invoke-static {p4, p1}, Landroidx/compose/ui/platform/q;->y0(FF)F

    .line 114
    move-result p1

    .line 115
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 118
    move-result p2

    .line 119
    int-to-long p2, p2

    .line 120
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 123
    move-result p1

    .line 124
    int-to-long v0, p1

    .line 125
    const/16 p1, 0x20

    .line 127
    shl-long p1, p2, p1

    .line 129
    const-wide p3, 0xffffffffL

    .line 134
    and-long/2addr p3, v0

    .line 135
    or-long/2addr p1, p3

    .line 136
    return-wide p1
.end method

.method private final y()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "sendAccessibilitySemanticsStructureChangeEvents"

    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 6
    :try_start_0
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->b()Landroidx/compose/ui/semantics/d0;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/d0;->e()Landroidx/compose/ui/semantics/z;

    .line 21
    move-result-object v0

    .line 22
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->H:Landroidx/compose/ui/platform/s4;

    .line 24
    invoke-direct {p0, v0, v1}, Landroidx/compose/ui/platform/q;->C0(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/platform/s4;)V

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 35
    const-string v0, "sendSemanticsPropertyChangeEvents"

    .line 37
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 40
    :try_start_1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/q;->I0(Landroidx/collection/q0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 47
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 50
    const-string v0, "updateSemanticsNodesCopyAndPanes"

    .line 52
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 55
    :try_start_2
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->i1()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 58
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 61
    return-void

    .line 62
    :catchall_1
    move-exception v0

    .line 63
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 66
    throw v0

    .line 67
    :catchall_2
    move-exception v0

    .line 68
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 71
    throw v0

    .line 72
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 75
    throw v0
.end method

.method private static final y0(FF)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 11
    if-nez v0, :cond_1

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result v0

    .line 17
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 20
    move-result v1

    .line 21
    cmpg-float v0, v0, v1

    .line 23
    if-gez v0, :cond_0

    .line 25
    return p0

    .line 26
    :cond_0
    return p1

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return p0
.end method

.method private final z(I)Z
    .locals 8

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->e0(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/high16 v0, -0x80000000

    .line 9
    iput v0, p0, Landroidx/compose/ui/platform/q;->k:I

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/platform/q;->m:Landroidx/core/view/accessibility/b0;

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 19
    const/16 v6, 0xc

    .line 21
    const/4 v7, 0x0

    .line 22
    const/high16 v3, 0x10000

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    move-object v1, p0

    .line 27
    move v2, p1

    .line 28
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/platform/q;->F0(Landroidx/compose/ui/platform/q;IILjava/lang/Integer;Ljava/util/List;ILjava/lang/Object;)Z

    .line 31
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method private final z0(Landroidx/compose/ui/semantics/z;)Z
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 16
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    .line 19
    move-result-object v3

    .line 20
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, v1

    .line 28
    :goto_0
    if-nez v2, :cond_1

    .line 30
    if-eqz v0, :cond_1

    .line 32
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_0

    .line 44
    sget-object v3, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 46
    invoke-virtual {v3}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    .line 49
    move-result-object v3

    .line 50
    invoke-static {v2, v3}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Landroidx/compose/ui/semantics/a;

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    if-nez v0, :cond_2

    .line 59
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->m()Lo0/j;

    .line 62
    move-result-object p1

    .line 63
    new-instance v0, Landroid/graphics/Rect;

    .line 65
    invoke-virtual {p1}, Lo0/j;->t()F

    .line 68
    move-result v1

    .line 69
    float-to-double v1, v1

    .line 70
    invoke-static {v1, v2}, Ljava/lang/Math;->floor(D)D

    .line 73
    move-result-wide v1

    .line 74
    double-to-float v1, v1

    .line 75
    float-to-int v1, v1

    .line 76
    invoke-virtual {p1}, Lo0/j;->B()F

    .line 79
    move-result v2

    .line 80
    float-to-double v2, v2

    .line 81
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 84
    move-result-wide v2

    .line 85
    double-to-float v2, v2

    .line 86
    float-to-int v2, v2

    .line 87
    invoke-virtual {p1}, Lo0/j;->x()F

    .line 90
    move-result v3

    .line 91
    float-to-double v3, v3

    .line 92
    invoke-static {v3, v4}, Ljava/lang/Math;->ceil(D)D

    .line 95
    move-result-wide v3

    .line 96
    double-to-float v3, v3

    .line 97
    invoke-static {v3}, Lkotlin/math/MathKt;->L0(F)I

    .line 100
    move-result v3

    .line 101
    invoke-virtual {p1}, Lo0/j;->j()F

    .line 104
    move-result p1

    .line 105
    float-to-double v4, p1

    .line 106
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 109
    move-result-wide v4

    .line 110
    double-to-float p1, v4

    .line 111
    invoke-static {p1}, Lkotlin/math/MathKt;->L0(F)I

    .line 114
    move-result p1

    .line 115
    invoke-direct {v0, v1, v2, v3, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 118
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 120
    invoke-virtual {p1, v0}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    .line 123
    move-result p1

    .line 124
    return p1

    .line 125
    :cond_2
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 127
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    invoke-static {}, Lo0/g;->c()J

    .line 133
    move-result-wide v1

    .line 134
    const/4 v3, 0x0

    .line 135
    move v4, v3

    .line 136
    :goto_1
    if-eqz v0, :cond_6

    .line 138
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 141
    move-result-object v5

    .line 142
    sget-object v6, Landroidx/compose/ui/semantics/r;->a:Landroidx/compose/ui/semantics/r;

    .line 144
    invoke-virtual {v6}, Landroidx/compose/ui/semantics/r;->y()Landroidx/compose/ui/semantics/j0;

    .line 147
    move-result-object v6

    .line 148
    invoke-static {v5, v6}, Landroidx/compose/ui/semantics/t;->a(Landroidx/compose/ui/semantics/s;Landroidx/compose/ui/semantics/j0;)Ljava/lang/Object;

    .line 151
    move-result-object v5

    .line 152
    check-cast v5, Landroidx/compose/ui/semantics/a;

    .line 154
    if-eqz v5, :cond_5

    .line 156
    invoke-direct {p0, p1, v0, v1, v2}, Landroidx/compose/ui/platform/q;->x0(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J

    .line 159
    move-result-wide v6

    .line 160
    invoke-direct {p0, p1, v0, v6, v7}, Landroidx/compose/ui/platform/q;->t(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;J)J

    .line 163
    move-result-wide v8

    .line 164
    invoke-virtual {v5}, Landroidx/compose/ui/semantics/a;->a()Lkotlin/Function;

    .line 167
    move-result-object v5

    .line 168
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 170
    const/4 v10, 0x1

    .line 171
    if-eqz v5, :cond_3

    .line 173
    const/16 v11, 0x20

    .line 175
    shr-long v11, v8, v11

    .line 177
    long-to-int v11, v11

    .line 178
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 181
    move-result v11

    .line 182
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 185
    move-result-object v11

    .line 186
    const-wide v12, 0xffffffffL

    .line 191
    and-long/2addr v8, v12

    .line 192
    long-to-int v8, v8

    .line 193
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 196
    move-result v8

    .line 197
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 200
    move-result-object v8

    .line 201
    invoke-interface {v5, v11, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 204
    move-result-object v5

    .line 205
    check-cast v5, Ljava/lang/Boolean;

    .line 207
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 210
    move-result v5

    .line 211
    if-ne v5, v10, :cond_3

    .line 213
    goto :goto_2

    .line 214
    :cond_3
    if-eqz v4, :cond_4

    .line 216
    :goto_2
    move v4, v10

    .line 217
    goto :goto_3

    .line 218
    :cond_4
    move v4, v3

    .line 219
    :goto_3
    invoke-static {v1, v2, v6, v7}, Lo0/g;->v(JJ)J

    .line 222
    move-result-wide v1

    .line 223
    :cond_5
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/z;->x()Landroidx/compose/ui/semantics/z;

    .line 226
    move-result-object v0

    .line 227
    goto :goto_1

    .line 228
    :cond_6
    return v4
.end method


# virtual methods
.method public final E(Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->i0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x7

    .line 14
    const/4 v3, 0x1

    .line 15
    const/high16 v4, -0x80000000

    .line 17
    if-eq v0, v2, :cond_3

    .line 19
    const/16 v2, 0x9

    .line 21
    if-eq v0, v2, :cond_3

    .line 23
    const/16 v2, 0xa

    .line 25
    if-eq v0, v2, :cond_1

    .line 27
    return v1

    .line 28
    :cond_1
    iget v0, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 30
    if-eq v0, v4, :cond_2

    .line 32
    invoke-direct {p0, v4}, Landroidx/compose/ui/platform/q;->h1(I)V

    .line 35
    return v3

    .line 36
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 38
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 50
    move-result v0

    .line 51
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 54
    move-result v1

    .line 55
    invoke-virtual {p0, v0, v1}, Landroidx/compose/ui/platform/q;->d0(FF)I

    .line 58
    move-result v0

    .line 59
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 61
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1, p1}, Landroid/view/View;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 68
    move-result p1

    .line 69
    invoke-direct {p0, v0}, Landroidx/compose/ui/platform/q;->h1(I)V

    .line 72
    if-ne v0, v4, :cond_4

    .line 74
    return p1

    .line 75
    :cond_4
    return v3
.end method

.method public final G()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/q;->e:Z

    .line 3
    return v0
.end method

.method public final L0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/ui/platform/q;->e:Z

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 6
    return-void
.end method

.method public final M()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->E:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->D:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final O0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 3
    return-void
.end method

.method public final P0(Landroidx/collection/x1;)V
    .locals 0
    .param p1    # Landroidx/collection/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    .line 3
    return-void
.end method

.method public final Q()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/q;->b:I

    .line 3
    return v0
.end method

.method public final Q0(Landroidx/collection/x1;)V
    .locals 0
    .param p1    # Landroidx/collection/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    .line 3
    return-void
.end method

.method public final S()Landroidx/collection/x1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->C:Landroidx/collection/x1;

    .line 3
    return-object v0
.end method

.method public final S0(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/accessibility/AccessibilityEvent;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final T()Landroidx/collection/x1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->B:Landroidx/collection/x1;

    .line 3
    return-object v0
.end method

.method public final T0(Ljava/lang/Boolean;)V
    .locals 0
    .param p1    # Ljava/lang/Boolean;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->h:Ljava/lang/Boolean;

    .line 3
    return-void
.end method

.method public final U0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/platform/q;->f:J

    .line 3
    return-void
.end method

.method public final W()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/view/accessibility/AccessibilityEvent;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->c:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final Y()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->h:Ljava/lang/Boolean;

    .line 3
    return-object v0
.end method

.method public final Z()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/platform/q;->f:J

    .line 3
    return-wide v0
.end method

.method public final c0()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

.method public final d0(FF)I
    .locals 12
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/ui/node/z1;->j(Landroidx/compose/ui/node/z1;ZILjava/lang/Object;)V

    .line 9
    new-instance v7, Landroidx/compose/ui/node/w;

    .line 11
    invoke-direct {v7}, Landroidx/compose/ui/node/w;-><init>()V

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->getRoot()Landroidx/compose/ui/node/l0;

    .line 19
    move-result-object v4

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    move-result p1

    .line 24
    int-to-long v0, p1

    .line 25
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    move-result p1

    .line 29
    int-to-long p1, p1

    .line 30
    const/16 v2, 0x20

    .line 32
    shl-long/2addr v0, v2

    .line 33
    const-wide v5, 0xffffffffL

    .line 38
    and-long/2addr p1, v5

    .line 39
    or-long v5, v0, p1

    .line 41
    const/16 v10, 0xc

    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v9, 0x0

    .line 46
    invoke-static/range {v4 .. v11}, Landroidx/compose/ui/node/l0;->X0(Landroidx/compose/ui/node/l0;JLandroidx/compose/ui/node/w;IZILjava/lang/Object;)V

    .line 49
    invoke-static {v7}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 52
    move-result p1

    .line 53
    :goto_0
    const/high16 p2, -0x80000000

    .line 55
    const/4 v0, -0x1

    .line 56
    if-ge v0, p1, :cond_3

    .line 58
    invoke-virtual {v7, p1}, Landroidx/compose/ui/node/w;->w(I)Landroidx/compose/ui/g0$d;

    .line 61
    move-result-object v0

    .line 62
    invoke-static {v0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 65
    move-result-object v0

    .line 66
    iget-object v1, p0, Landroidx/compose/ui/platform/q;->a:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 68
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidComposeView;->J1()Landroidx/compose/ui/platform/AndroidViewsHandler;

    .line 71
    move-result-object v1

    .line 72
    invoke-virtual {v1}, Landroidx/compose/ui/platform/AndroidViewsHandler;->c()Ljava/util/HashMap;

    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 82
    if-eqz v1, :cond_0

    .line 84
    return p2

    .line 85
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->D0()Landroidx/compose/ui/node/k1;

    .line 88
    move-result-object p2

    .line 89
    const/16 v1, 0x8

    .line 91
    invoke-virtual {p2, v1}, Landroidx/compose/ui/node/k1;->s(I)Z

    .line 94
    move-result p2

    .line 95
    if-nez p2, :cond_1

    .line 97
    goto :goto_1

    .line 98
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->Z()I

    .line 101
    move-result p2

    .line 102
    invoke-direct {p0, p2}, Landroidx/compose/ui/platform/q;->B0(I)I

    .line 105
    move-result p2

    .line 106
    invoke-static {v0, v3}, Landroidx/compose/ui/semantics/a0;->a(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/ui/semantics/z;

    .line 109
    move-result-object v0

    .line 110
    invoke-static {v0}, Landroidx/compose/ui/semantics/e0;->o(Landroidx/compose/ui/semantics/z;)Z

    .line 113
    move-result v1

    .line 114
    if-nez v1, :cond_2

    .line 116
    goto :goto_1

    .line 117
    :cond_2
    invoke-static {v0}, Landroidx/compose/ui/semantics/c0;->a(Landroidx/compose/ui/semantics/z;)Z

    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_3

    .line 123
    :goto_1
    add-int/lit8 p1, p1, -0x1

    .line 125
    goto :goto_0

    .line 126
    :cond_3
    return p2
.end method

.method public final g0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/platform/q;->e:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 7
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->L()Ljava/util/List;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/util/Collection;

    .line 19
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    return v0

    .line 28
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 29
    return v0
.end method

.method public getAccessibilityNodeProvider(Landroid/view/View;)Landroidx/core/view/accessibility/g0;
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->j:Landroidx/compose/ui/platform/q$d;

    .line 3
    return-object p1
.end method

.method public final m0(Landroidx/compose/ui/node/l0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/node/l0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 4
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/ui/platform/q;->l0(Landroidx/compose/ui/node/l0;)V

    .line 14
    return-void
.end method

.method public final n0()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/q;->x:Z

    .line 4
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->O()Landroid/os/Handler;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    iget-boolean v2, p0, Landroidx/compose/ui/platform/q;->I:Z

    .line 16
    if-nez v2, :cond_0

    .line 18
    if-eqz v1, :cond_0

    .line 20
    iput-boolean v0, p0, Landroidx/compose/ui/platform/q;->I:Z

    .line 22
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->M:Ljava/lang/Runnable;

    .line 24
    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    :cond_0
    return-void
.end method

.method public onAccessibilityStateChanged(Z)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 4
    return-void
.end method

.method public onTouchExplorationStateChanged(Z)V
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 4
    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 3
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Landroidx/compose/ui/platform/q;->g:Ljava/util/List;

    .line 12
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 14
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->addAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    .line 17
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 19
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 22
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->O()Landroid/os/Handler;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->M:Ljava/lang/Runnable;

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 13
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 15
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->removeAccessibilityStateChangeListener(Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;)Z

    .line 18
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->d:Landroid/view/accessibility/AccessibilityManager;

    .line 20
    invoke-virtual {p1, p0}, Landroid/view/accessibility/AccessibilityManager;->removeTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 23
    return-void
.end method

.method public final v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/ui/platform/q$f;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/ui/platform/q$f;

    .line 8
    iget v1, v0, Landroidx/compose/ui/platform/q$f;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/platform/q$f;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/platform/q$f;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/ui/platform/q$f;-><init>(Landroidx/compose/ui/platform/q;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/ui/platform/q$f;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/platform/q$f;->e:I

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 36
    if-eq v2, v5, :cond_3

    .line 38
    if-ne v2, v4, :cond_2

    .line 40
    iget-object v2, v0, Landroidx/compose/ui/platform/q$f;->b:Ljava/lang/Object;

    .line 42
    check-cast v2, Lkotlinx/coroutines/channels/r;

    .line 44
    iget-object v6, v0, Landroidx/compose/ui/platform/q$f;->a:Ljava/lang/Object;

    .line 46
    check-cast v6, Landroidx/collection/b2;

    .line 48
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    :cond_1
    move-object p1, v6

    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto/16 :goto_5

    .line 56
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 58
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :cond_3
    iget-object v2, v0, Landroidx/compose/ui/platform/q$f;->b:Ljava/lang/Object;

    .line 66
    check-cast v2, Lkotlinx/coroutines/channels/r;

    .line 68
    iget-object v6, v0, Landroidx/compose/ui/platform/q$f;->a:Ljava/lang/Object;

    .line 70
    check-cast v6, Landroidx/collection/b2;

    .line 72
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 79
    :try_start_2
    new-instance p1, Landroidx/collection/b2;

    .line 81
    const/4 v2, 0x0

    .line 82
    invoke-direct {p1, v3, v5, v2}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 85
    iget-object v2, p0, Landroidx/compose/ui/platform/q;->w:Lkotlinx/coroutines/channels/p;

    .line 87
    invoke-interface {v2}, Lkotlinx/coroutines/channels/l0;->iterator()Lkotlinx/coroutines/channels/r;

    .line 90
    move-result-object v2

    .line 91
    :goto_1
    iput-object p1, v0, Landroidx/compose/ui/platform/q$f;->a:Ljava/lang/Object;

    .line 93
    iput-object v2, v0, Landroidx/compose/ui/platform/q$f;->b:Ljava/lang/Object;

    .line 95
    iput v5, v0, Landroidx/compose/ui/platform/q$f;->e:I

    .line 97
    invoke-interface {v2, v0}, Lkotlinx/coroutines/channels/r;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    move-result-object v6

    .line 101
    if-ne v6, v1, :cond_5

    .line 103
    goto :goto_4

    .line 104
    :cond_5
    move-object v9, v6

    .line 105
    move-object v6, p1

    .line 106
    move-object p1, v9

    .line 107
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 109
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_8

    .line 115
    invoke-interface {v2}, Lkotlinx/coroutines/channels/r;->next()Ljava/lang/Object;

    .line 118
    invoke-virtual {p0}, Landroidx/compose/ui/platform/q;->g0()Z

    .line 121
    move-result p1

    .line 122
    if-eqz p1, :cond_7

    .line 124
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 126
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 129
    move-result p1

    .line 130
    move v7, v3

    .line 131
    :goto_3
    if-ge v7, p1, :cond_6

    .line 133
    iget-object v8, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 135
    invoke-virtual {v8, v7}, Landroidx/collection/d;->t(I)Ljava/lang/Object;

    .line 138
    move-result-object v8

    .line 139
    check-cast v8, Landroidx/compose/ui/node/l0;

    .line 141
    invoke-direct {p0, v8, v6}, Landroidx/compose/ui/platform/q;->J0(Landroidx/compose/ui/node/l0;Landroidx/collection/b2;)V

    .line 144
    invoke-direct {p0, v8}, Landroidx/compose/ui/platform/q;->K0(Landroidx/compose/ui/node/l0;)V

    .line 147
    add-int/lit8 v7, v7, 0x1

    .line 149
    goto :goto_3

    .line 150
    :cond_6
    invoke-virtual {v6}, Landroidx/collection/b2;->K()V

    .line 153
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->O()Landroid/os/Handler;

    .line 156
    move-result-object p1

    .line 157
    iget-boolean v7, p0, Landroidx/compose/ui/platform/q;->I:Z

    .line 159
    if-nez v7, :cond_7

    .line 161
    if-eqz p1, :cond_7

    .line 163
    iput-boolean v5, p0, Landroidx/compose/ui/platform/q;->I:Z

    .line 165
    iget-object v7, p0, Landroidx/compose/ui/platform/q;->M:Ljava/lang/Runnable;

    .line 167
    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 170
    :cond_7
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 172
    invoke-virtual {p1}, Landroidx/collection/d;->clear()V

    .line 175
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->p:Landroidx/collection/a2;

    .line 177
    invoke-virtual {p1}, Landroidx/collection/a2;->P()V

    .line 180
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->q:Landroidx/collection/a2;

    .line 182
    invoke-virtual {p1}, Landroidx/collection/a2;->P()V

    .line 185
    iget-wide v7, p0, Landroidx/compose/ui/platform/q;->f:J

    .line 187
    iput-object v6, v0, Landroidx/compose/ui/platform/q$f;->a:Ljava/lang/Object;

    .line 189
    iput-object v2, v0, Landroidx/compose/ui/platform/q$f;->b:Ljava/lang/Object;

    .line 191
    iput v4, v0, Landroidx/compose/ui/platform/q$f;->e:I

    .line 193
    invoke-static {v7, v8, v0}, Lkotlinx/coroutines/c1;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 196
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 197
    if-ne p1, v1, :cond_1

    .line 199
    :goto_4
    return-object v1

    .line 200
    :cond_8
    iget-object p1, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 202
    invoke-virtual {p1}, Landroidx/collection/d;->clear()V

    .line 205
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    return-object p1

    .line 208
    :goto_5
    iget-object v0, p0, Landroidx/compose/ui/platform/q;->v:Landroidx/collection/d;

    .line 210
    invoke-virtual {v0}, Landroidx/collection/d;->clear()V

    .line 213
    throw p1
.end method

.method public final w(ZIJ)Z
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_0
    invoke-direct {p0}, Landroidx/compose/ui/platform/q;->K()Landroidx/collection/q0;

    .line 24
    move-result-object v1

    .line 25
    move-object v0, p0

    .line 26
    move v2, p1

    .line 27
    move v3, p2

    .line 28
    move-wide v4, p3

    .line 29
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/platform/q;->x(Landroidx/collection/q0;ZIJ)Z

    .line 32
    move-result p1

    .line 33
    return p1
.end method
