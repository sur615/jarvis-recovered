.class public final synthetic Landroidx/room/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Landroidx/room/QueryInterceptorDatabase;

.field public final synthetic d:Lo0/i;

.field public final synthetic e:Landroidx/room/QueryInterceptorProgram;


# direct methods
.method public synthetic constructor <init>(Landroidx/room/QueryInterceptorDatabase;Lo0/i;Landroidx/room/QueryInterceptorProgram;I)V
    .locals 0

    iput p4, p0, Landroidx/room/e;->b:I

    iput-object p1, p0, Landroidx/room/e;->c:Landroidx/room/QueryInterceptorDatabase;

    iput-object p2, p0, Landroidx/room/e;->d:Lo0/i;

    iput-object p3, p0, Landroidx/room/e;->e:Landroidx/room/QueryInterceptorProgram;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroidx/room/e;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/room/e;->e:Landroidx/room/QueryInterceptorProgram;

    iget-object v1, p0, Landroidx/room/e;->c:Landroidx/room/QueryInterceptorDatabase;

    iget-object v2, p0, Landroidx/room/e;->d:Lo0/i;

    invoke-static {v1, v2, v0}, Landroidx/room/QueryInterceptorDatabase;->r(Landroidx/room/QueryInterceptorDatabase;Lo0/i;Landroidx/room/QueryInterceptorProgram;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/room/e;->e:Landroidx/room/QueryInterceptorProgram;

    iget-object v1, p0, Landroidx/room/e;->c:Landroidx/room/QueryInterceptorDatabase;

    iget-object v2, p0, Landroidx/room/e;->d:Lo0/i;

    invoke-static {v1, v2, v0}, Landroidx/room/QueryInterceptorDatabase;->q(Landroidx/room/QueryInterceptorDatabase;Lo0/i;Landroidx/room/QueryInterceptorProgram;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
