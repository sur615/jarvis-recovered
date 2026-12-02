.class public final Ly0/e;
.super Landroid/webkit/WebMessagePort$WebMessageCallback;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, Ly0/e;->a:I

    invoke-direct {p0}, Landroid/webkit/WebMessagePort$WebMessageCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public final onMessage(Landroid/webkit/WebMessagePort;Landroid/webkit/WebMessage;)V
    .locals 0

    iget p1, p0, Ly0/e;->a:I

    packed-switch p1, :pswitch_data_0

    invoke-static {p2}, Ly0/g;->d(Landroid/webkit/WebMessage;)Lx0/b;

    const/4 p1, 0x0

    throw p1

    :pswitch_0
    invoke-static {p2}, Ly0/g;->d(Landroid/webkit/WebMessage;)Lx0/b;

    const/4 p1, 0x0

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
