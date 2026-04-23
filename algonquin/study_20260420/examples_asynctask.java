public class examples_asynctask {

    // Simulating the AsyncTask state
    static String result = "";

    public static void main(String[] args) throws InterruptedException {

        System.out.println("[main] Starting task...");
        System.out.println("[main] UI is free while task runs in background");

        // Simulating execute() — starts the background thread
        Thread backgroundThread = new Thread(() -> {

            // Simulating doInBackground()
            System.out.println("\n[doInBackground] Task started on background thread");
            System.out.println("[doInBackground] Thread: " + Thread.currentThread().getName());

            // Simulating publishProgress(25)
            onProgressUpdate(25);
            simulateWork(1000); // simulates 1 second of work

            // Simulating publishProgress(50)
            onProgressUpdate(50);
            simulateWork(1000);

            // Simulating publishProgress(75)
            onProgressUpdate(75);
            simulateWork(1000);

            // Simulating return "Done"
            result = "Done";
            System.out.println("[doInBackground] Returning result: " + result);

            // Simulating onPostExecute() — called after doInBackground returns
            onPostExecute(result);
        });

        // Naming the thread to visualize it clearly
        backgroundThread.setName("BackgroundThread");
        backgroundThread.start();

        // Waiting for the thread to finish before exiting
        backgroundThread.join();

        System.out.println("\n[main] Task finished.");
    }

    // Simulating onProgressUpdate(Integer... args)
    static void onProgressUpdate(int progress) {
        System.out.println("[onProgressUpdate] Progress: " + progress + "%");
    }

    // Simulating onPostExecute(String fromDoInBackground)
    static void onPostExecute(String fromDoInBackground) {
        System.out.println("\n[onPostExecute] Result received: " + fromDoInBackground);
        System.out.println("[onPostExecute] UI can now be updated safely");
    }

    // Simulating time-consuming work (HTTP request, database query, etc.)
    static void simulateWork(int milliseconds) {
        try {
            Thread.sleep(milliseconds); // pauses the thread
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }
    }
}