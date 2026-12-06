import { useEffect } from "react";
import Base from "../components/Base";
import { Container } from "reactstrap";
import { loadDashboard } from "../services/dashboard-service";

const Home = () => {

    useEffect(() => {
        //load all the dashboard data from server
        loadDashboardData();
    }, []);

    const loadDashboardData = async () => {
        try {
            const data = await loadDashboard();
            console.log(data);
        } catch (err) {
            console.error("Error in loading dashboard");
        }
    }
    return (
        <Base>
            <Container className="mt-3">
                <div>
                    <h1>This is Home page</h1>
                </div>
            </Container>
        </Base>
    );
};

export default Home;