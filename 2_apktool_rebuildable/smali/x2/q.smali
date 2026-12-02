.class public final Lx2/q;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:Lv2/i;

.field public c:[B

.field public d:I

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:[Lw2/d;

.field public final synthetic i:Ld2/h;

.field public final synthetic j:Lw2/e;


# direct methods
.method public constructor <init>([Lw2/d;Lk2/q;Lw2/e;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lx2/q;->h:[Lw2/d;

    check-cast p2, Ld2/h;

    iput-object p2, p0, Lx2/q;->i:Ld2/h;

    iput-object p3, p0, Lx2/q;->j:Lw2/e;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 4

    new-instance v0, Lx2/q;

    iget-object v1, p0, Lx2/q;->i:Ld2/h;

    iget-object v2, p0, Lx2/q;->h:[Lw2/d;

    iget-object v3, p0, Lx2/q;->j:Lw2/e;

    invoke-direct {v0, v2, v1, v3, p2}, Lx2/q;-><init>([Lw2/d;Lk2/q;Lw2/e;Lb2/d;)V

    iput-object p1, v0, Lx2/q;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, Lx2/q;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, Lx2/q;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, Lx2/q;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, Lx2/q;->f:I

    sget-object v3, Lx2/c;->c:LZ/p;

    sget-object v4, LX1/j;->a:LX1/j;

    const/4 v5, 0x1

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v8, 0x2

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-eq v2, v8, :cond_1

    if-ne v2, v6, :cond_0

    iget v2, v0, Lx2/q;->e:I

    iget v6, v0, Lx2/q;->d:I

    iget-object v9, v0, Lx2/q;->c:[B

    iget-object v10, v0, Lx2/q;->b:Lv2/i;

    iget-object v11, v0, Lx2/q;->g:Ljava/lang/Object;

    check-cast v11, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget v2, v0, Lx2/q;->e:I

    iget v6, v0, Lx2/q;->d:I

    iget-object v9, v0, Lx2/q;->c:[B

    iget-object v10, v0, Lx2/q;->b:Lv2/i;

    iget-object v11, v0, Lx2/q;->g:Ljava/lang/Object;

    check-cast v11, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move v12, v8

    goto/16 :goto_1

    :cond_2
    iget v2, v0, Lx2/q;->e:I

    iget v6, v0, Lx2/q;->d:I

    iget-object v9, v0, Lx2/q;->c:[B

    iget-object v10, v0, Lx2/q;->b:Lv2/i;

    iget-object v11, v0, Lx2/q;->g:Ljava/lang/Object;

    check-cast v11, [Ljava/lang/Object;

    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    move-object/from16 v12, p1

    check-cast v12, Lv2/m;

    iget-object v12, v12, Lv2/m;->a:Ljava/lang/Object;

    goto/16 :goto_2

    :cond_3
    invoke-static/range {p1 .. p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object v2, v0, Lx2/q;->g:Ljava/lang/Object;

    check-cast v2, Lt2/t;

    iget-object v15, v0, Lx2/q;->h:[Lw2/d;

    array-length v14, v15

    if-nez v14, :cond_4

    return-object v4

    :cond_4
    new-array v13, v14, [Ljava/lang/Object;

    const/4 v12, 0x0

    invoke-static {v13, v3, v12, v14}, LY1/h;->Y([Ljava/lang/Object;LZ/p;II)V

    const/4 v9, 0x6

    invoke-static {v14, v9, v7}, Lv2/j;->a(IILv2/a;)Lv2/e;

    move-result-object v16

    new-instance v11, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v11, v14}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    move v10, v12

    :goto_0
    if-ge v10, v14, :cond_5

    new-instance v9, Lx2/p;

    const/16 v17, 0x0

    move-object/from16 p1, v9

    move/from16 v18, v10

    move-object v10, v15

    move-object/from16 v19, v11

    move/from16 v11, v18

    move/from16 v20, v12

    move-object/from16 v12, v19

    move-object/from16 v21, v13

    move-object/from16 v13, v16

    move v8, v14

    move-object/from16 v14, v17

    invoke-direct/range {v9 .. v14}, Lx2/p;-><init>([Lw2/d;ILjava/util/concurrent/atomic/AtomicInteger;Lv2/e;Lb2/d;)V

    invoke-static {v2, v7, v7, v9, v6}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    add-int/lit8 v10, v18, 0x1

    move v14, v8

    move-object/from16 v11, v19

    move/from16 v12, v20

    move-object/from16 v13, v21

    const/4 v8, 0x2

    goto :goto_0

    :cond_5
    move/from16 v20, v12

    move-object/from16 v21, v13

    move v8, v14

    new-array v9, v8, [B

    move v6, v8

    move-object/from16 v10, v16

    move/from16 v2, v20

    move-object/from16 v11, v21

    :cond_6
    :goto_1
    add-int/2addr v2, v5

    int-to-byte v2, v2

    iput-object v11, v0, Lx2/q;->g:Ljava/lang/Object;

    iput-object v10, v0, Lx2/q;->b:Lv2/i;

    iput-object v9, v0, Lx2/q;->c:[B

    iput v6, v0, Lx2/q;->d:I

    iput v2, v0, Lx2/q;->e:I

    iput v5, v0, Lx2/q;->f:I

    invoke-interface {v10, v0}, Lv2/w;->d(Lx2/q;)Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v1, :cond_7

    return-object v1

    :cond_7
    :goto_2
    instance-of v8, v12, Lv2/l;

    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    move-object v12, v7

    :goto_3
    check-cast v12, LY1/u;

    if-nez v12, :cond_9

    return-object v4

    :cond_9
    iget v8, v12, LY1/u;->a:I

    aget-object v13, v11, v8

    iget-object v12, v12, LY1/u;->b:Ljava/lang/Object;

    aput-object v12, v11, v8

    if-ne v13, v3, :cond_a

    add-int/lit8 v6, v6, -0x1

    :cond_a
    aget-byte v12, v9, v8

    if-eq v12, v2, :cond_c

    int-to-byte v12, v2

    aput-byte v12, v9, v8

    invoke-interface {v10}, Lv2/w;->e()Ljava/lang/Object;

    move-result-object v8

    instance-of v12, v8, Lv2/l;

    if-nez v12, :cond_b

    goto :goto_4

    :cond_b
    move-object v8, v7

    :goto_4
    move-object v12, v8

    check-cast v12, LY1/u;

    if-nez v12, :cond_9

    :cond_c
    if-nez v6, :cond_6

    iget-object v8, v0, Lx2/q;->i:Ld2/h;

    iput-object v11, v0, Lx2/q;->g:Ljava/lang/Object;

    iput-object v10, v0, Lx2/q;->b:Lv2/i;

    iput-object v9, v0, Lx2/q;->c:[B

    iput v6, v0, Lx2/q;->d:I

    iput v2, v0, Lx2/q;->e:I

    const/4 v12, 0x2

    iput v12, v0, Lx2/q;->f:I

    iget-object v13, v0, Lx2/q;->j:Lw2/e;

    invoke-interface {v8, v13, v11, v0}, Lk2/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v1, :cond_6

    return-object v1
.end method
