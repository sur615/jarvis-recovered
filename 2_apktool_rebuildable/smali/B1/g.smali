.class public final enum LB1/g;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LB1/g;

.field public static final enum c:LB1/g;

.field public static final enum d:LB1/g;

.field public static final enum e:LB1/g;

.field public static final enum f:LB1/g;

.field public static final enum g:LB1/g;

.field public static final enum h:LB1/g;

.field public static final enum i:LB1/g;

.field public static final enum j:LB1/g;

.field public static final enum k:LB1/g;

.field public static final enum l:LB1/g;

.field public static final enum m:LB1/g;

.field public static final enum n:LB1/g;

.field public static final enum o:LB1/g;

.field public static final synthetic p:[LB1/g;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    new-instance v0, LB1/g;

    const-string v1, "IDLE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v1, LB1/g;

    const-string v2, "UNDERSTANDING"

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v1, LB1/g;->b:LB1/g;

    new-instance v2, LB1/g;

    const-string v3, "PLANNING"

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v2, LB1/g;->c:LB1/g;

    new-instance v3, LB1/g;

    const-string v4, "OBSERVING"

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, LB1/g;->d:LB1/g;

    new-instance v4, LB1/g;

    const-string v5, "RESOLVING_TARGET"

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v4, LB1/g;->e:LB1/g;

    new-instance v5, LB1/g;

    const-string v6, "ACTING"

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v5, LB1/g;->f:LB1/g;

    new-instance v6, LB1/g;

    const-string v7, "VERIFYING"

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v6, LB1/g;->g:LB1/g;

    new-instance v7, LB1/g;

    const-string v8, "CONTINUING"

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v7, LB1/g;->h:LB1/g;

    new-instance v8, LB1/g;

    const-string v9, "REPLANNING"

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v8, LB1/g;->i:LB1/g;

    new-instance v9, LB1/g;

    const-string v10, "RECOVERING"

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v9, LB1/g;->j:LB1/g;

    new-instance v10, LB1/g;

    const-string v11, "WAITING_FOR_UI"

    const/16 v12, 0xa

    invoke-direct {v10, v11, v12}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v10, LB1/g;->k:LB1/g;

    new-instance v11, LB1/g;

    const-string v12, "PAUSED"

    const/16 v13, 0xb

    invoke-direct {v11, v12, v13}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    new-instance v12, LB1/g;

    const-string v13, "BLOCKED"

    const/16 v14, 0xc

    invoke-direct {v12, v13, v14}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v12, LB1/g;->l:LB1/g;

    new-instance v13, LB1/g;

    const-string v14, "COMPLETED"

    const/16 v15, 0xd

    invoke-direct {v13, v14, v15}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v13, LB1/g;->m:LB1/g;

    new-instance v14, LB1/g;

    const-string v15, "FAILED"

    move-object/from16 v16, v13

    const/16 v13, 0xe

    invoke-direct {v14, v15, v13}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v14, LB1/g;->n:LB1/g;

    new-instance v15, LB1/g;

    const-string v13, "CANCELLED"

    move-object/from16 v17, v14

    const/16 v14, 0xf

    invoke-direct {v15, v13, v14}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v15, LB1/g;->o:LB1/g;

    move-object/from16 v13, v16

    move-object/from16 v14, v17

    filled-new-array/range {v0 .. v15}, [LB1/g;

    move-result-object v0

    sput-object v0, LB1/g;->p:[LB1/g;

    invoke-static {v0}, LK2/l;->Y([Ljava/lang/Enum;)Le2/b;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LB1/g;
    .locals 1

    const-class v0, LB1/g;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LB1/g;

    return-object p0
.end method

.method public static values()[LB1/g;
    .locals 1

    sget-object v0, LB1/g;->p:[LB1/g;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LB1/g;

    return-object v0
.end method
