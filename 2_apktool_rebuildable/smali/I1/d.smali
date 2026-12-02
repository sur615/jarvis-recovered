.class public final LI1/d;
.super Landroidx/room/EntityDeletionOrUpdateAdapter;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(Landroidx/room/RoomDatabase;I)V
    .locals 0

    iput p2, p0, LI1/d;->a:I

    invoke-direct {p0, p1}, Landroidx/room/EntityDeletionOrUpdateAdapter;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public final bind(Lo0/j;Ljava/lang/Object;)V
    .locals 3

    iget v0, p0, LI1/d;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, LI1/j;

    iget-wide v0, p2, LI1/j;->a:J

    const/4 v2, 0x1

    invoke-interface {p1, v2, v0, v1}, Lo0/h;->bindLong(IJ)V

    const/4 v0, 0x2

    iget-object v1, p2, LI1/j;->b:Ljava/lang/String;

    if-nez v1, :cond_0

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_0
    const/4 v0, 0x3

    iget-object v1, p2, LI1/j;->c:Ljava/lang/String;

    if-nez v1, :cond_1

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_1
    const/4 v0, 0x4

    iget-object v1, p2, LI1/j;->d:Ljava/lang/String;

    if-nez v1, :cond_2

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_2

    :cond_2
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_2
    const/4 v0, 0x5

    iget-object v1, p2, LI1/j;->e:Ljava/lang/String;

    if-nez v1, :cond_3

    invoke-interface {p1, v0}, Lo0/h;->bindNull(I)V

    goto :goto_3

    :cond_3
    invoke-interface {p1, v0, v1}, Lo0/h;->bindString(ILjava/lang/String;)V

    :goto_3
    const/4 v0, 0x6

    iget-wide v1, p2, LI1/j;->f:J

    invoke-interface {p1, v0, v1, v2}, Lo0/h;->bindLong(IJ)V

    const/4 v0, 0x7

    iget-wide v1, p2, LI1/j;->a:J

    invoke-interface {p1, v0, v1, v2}, Lo0/h;->bindLong(IJ)V

    return-void

    :pswitch_0
    check-cast p2, LI1/j;

    iget-wide v0, p2, LI1/j;->a:J

    const/4 p2, 0x1

    invoke-interface {p1, p2, v0, v1}, Lo0/h;->bindLong(IJ)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final createQuery()Ljava/lang/String;
    .locals 1

    iget v0, p0, LI1/d;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "UPDATE OR ABORT `memories` SET `id` = ?,`category` = ?,`key` = ?,`value` = ?,`rawText` = ?,`timestamp` = ? WHERE `id` = ?"

    return-object v0

    :pswitch_0
    const-string v0, "DELETE FROM `memories` WHERE `id` = ?"

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
