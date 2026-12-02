.class public final LI1/e;
.super Landroidx/room/SharedSQLiteStatement;
.source "SourceFile"


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(Landroidx/room/RoomDatabase;I)V
    .locals 0

    iput p2, p0, LI1/e;->a:I

    invoke-direct {p0, p1}, Landroidx/room/SharedSQLiteStatement;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public final createQuery()Ljava/lang/String;
    .locals 1

    iget v0, p0, LI1/e;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "DELETE FROM memories"

    return-object v0

    :pswitch_0
    const-string v0, "DELETE FROM memories WHERE rawText LIKE \'%\' || ? || \'%\' OR `key` LIKE \'%\' || ? || \'%\' OR `value` LIKE \'%\' || ? || \'%\'"

    return-object v0

    :pswitch_1
    const-string v0, "DELETE FROM memories WHERE id = ?"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
