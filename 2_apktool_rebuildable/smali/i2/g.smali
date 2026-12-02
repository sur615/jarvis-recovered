.class public final Li2/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr2/g;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/io/File;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Li2/g;->a:I

    sget-object v0, Li2/h;->b:Li2/h;

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Li2/g;->b:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Li2/g;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lk2/a;Lk2/l;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Li2/g;->a:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Lkotlin/jvm/internal/j;

    iput-object p1, p0, Li2/g;->b:Ljava/lang/Object;

    iput-object p2, p0, Li2/g;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lr2/g;Lk2/l;I)V
    .locals 0

    .line 1
    iput p3, p0, Li2/g;->a:I

    iput-object p1, p0, Li2/g;->b:Ljava/lang/Object;

    iput-object p2, p0, Li2/g;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 2

    iget v0, p0, Li2/g;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LP/u;

    invoke-direct {v0, p0}, LP/u;-><init>(Li2/g;)V

    return-object v0

    :pswitch_0
    new-instance v0, Lr2/f;

    invoke-direct {v0, p0}, Lr2/f;-><init>(Li2/g;)V

    return-object v0

    :pswitch_1
    new-instance v0, Li2/e;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Li2/e;-><init>(Li2/g;B)V

    return-object v0

    :pswitch_2
    new-instance v0, Li2/e;

    invoke-direct {v0, p0}, Li2/e;-><init>(Li2/g;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
