.class public final Lb/s;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lb/z;


# direct methods
.method public synthetic constructor <init>(Lb/z;I)V
    .locals 0

    iput p2, p0, Lb/s;->b:I

    iput-object p1, p0, Lb/s;->c:Lb/z;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lb/s;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lb/s;->c:Lb/z;

    invoke-virtual {v0}, Lb/z;->c()V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lb/s;->c:Lb/z;

    invoke-virtual {v0}, Lb/z;->b()V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lb/s;->c:Lb/z;

    invoke-virtual {v0}, Lb/z;->c()V

    sget-object v0, LX1/j;->a:LX1/j;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
