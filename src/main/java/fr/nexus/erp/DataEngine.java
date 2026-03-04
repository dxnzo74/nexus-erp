package fr.nexus.erp;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import static org.apache.spark.sql.functions.*;

public class DataEngine {
    public static void runPipeline() {
        // Force la configuration Windows pour Spark
        System.setProperty("hadoop.home.dir", "C:/");

        SparkSession spark = SparkSession.builder()
                .appName("NexusETL")
                .master("local[*]")
                .config("spark.driver.host", "127.0.0.1") // Force l'adresse locale
                .getOrCreate();

        // Désactive les logs d'erreur Hadoop/Spark qui bloquent l'exécution
        spark.sparkContext().setLogLevel("ERROR");

        try {
            Dataset<Row> df = spark.read().format("jdbc")
                    .option("url", "jdbc:mysql://localhost:3306/nexus_erp")
                    .option("driver", "com.mysql.cj.jdbc.Driver")
                    .option("dbtable", "server_logs")
                    .option("user", "root")
                    .option("password", "")
                    .load();

            // Nettoyage des données (Phase 4)
            Dataset<Row> cleanDf = df.filter(col("region").isNotNull())
                    .orderBy(col("region"), col("nom_serveur"));

            // Archivage
            cleanDf.write().mode("overwrite")
                    .partitionBy("region")
                    .json("archives_logs_serveurs");

            System.out.println("ARCHIVAGE REUSSI !");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            spark.stop();
        }
    }
}