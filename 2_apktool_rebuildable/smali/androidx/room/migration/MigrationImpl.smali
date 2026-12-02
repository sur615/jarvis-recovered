.class final Landroidx/room/migration/MigrationImpl;
.super Landroidx/room/migration/Migration;
.source "SourceFile"


# instance fields
.field private final migrateCallback:Lk2/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk2/l;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILk2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lk2/l;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Landroidx/room/migration/Migration;-><init>(II)V

    iput-object p3, p0, Landroidx/room/migration/MigrationImpl;->migrateCallback:Lk2/l;

    return-void
.end method


# virtual methods
.method public final getMigrateCallback()Lk2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk2/l;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/room/migration/MigrationImpl;->migrateCallback:Lk2/l;

    return-object v0
.end method

.method public migrate(Lo0/b;)V
    .locals 1

    iget-object v0, p0, Landroidx/room/migration/MigrationImpl;->migrateCallback:Lk2/l;

    invoke-interface {v0, p1}, Lk2/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
