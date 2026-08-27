import { useEffect, useState } from "react";
import "./App.css";

function App() {
  const [jobs, setJobs] = useState([]);

  const [stats, setStats] = useState({
    total: 0,
    applied: 0,
    interview: 0,
    rejected: 0,
    offer: 0,
  });

  const [newJob, setNewJob] = useState({
    company: "",
    position: "",
    country: "",
    status: "Applied",
    salary: "",
  });

  const [editingId, setEditingId] = useState(null);

  // Search + Filter
  const [searchCompany, setSearchCompany] = useState("");
  const [filterStatus, setFilterStatus] = useState("");

  // Pagination
  const [currentPage, setCurrentPage] = useState(0);
  const [totalPages, setTotalPages] = useState(0);

  const pageSize = 5;

  useEffect(() => {
    fetchJobs(0);
    fetchStats();
  }, []);

  // جلب الوظائف مع Pagination + Search + Filter
  const fetchJobs = (
    page = 0,
    company = searchCompany,
    status = filterStatus
  ) => {
    const params = new URLSearchParams();

    params.append("page", page);
    params.append("size", pageSize);
    params.append("sortBy", "company");
    params.append("direction", "asc");

    if (company.trim() !== "") {
      params.append("company", company);
    }

    if (status !== "") {
      params.append("status", status);
    }

    fetch(
      `http://localhost:8081/api/jobs/advanced?${params.toString()}`
    )
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch jobs");
        }

        return response.json();
      })
      .then((data) => {
        setJobs(data.content);
        setCurrentPage(data.number);
        setTotalPages(data.totalPages);
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  };

  // جلب الإحصائيات
  const fetchStats = () => {
    fetch("http://localhost:8081/api/jobs/stats")
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to fetch statistics");
        }

        return response.json();
      })
      .then((data) => {
        setStats(data);
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  };

  // تغيير بيانات الفورم
  const handleChange = (event) => {
    const { name, value } = event.target;

    setNewJob({
      ...newJob,
      [name]: value,
    });
  };

  // إضافة أو تعديل
  const handleSubmit = (event) => {
    event.preventDefault();

    const jobToSend = {
      ...newJob,
      salary:
        newJob.salary === ""
          ? null
          : Number(newJob.salary),
    };

    // تعديل
    if (editingId !== null) {
      fetch(
        `http://localhost:8081/api/jobs/${editingId}`,
        {
          method: "PUT",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(jobToSend),
        }
      )
        .then((response) => {
          if (!response.ok) {
            throw new Error("Failed to update job");
          }

          return response.json();
        })
        .then(() => {
          resetForm();
          fetchJobs(currentPage);
          fetchStats();
        })
        .catch((error) => {
          console.error("Error:", error);
        });

      return;
    }

    // إضافة
    fetch("http://localhost:8081/api/jobs", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(jobToSend),
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to add job");
        }

        return response.json();
      })
      .then(() => {
        resetForm();

        setCurrentPage(0);
        fetchJobs(0);
        fetchStats();
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  };

  // حذف
  const handleDelete = (id) => {
    fetch(`http://localhost:8081/api/jobs/${id}`, {
      method: "DELETE",
    })
      .then((response) => {
        if (!response.ok) {
          throw new Error("Failed to delete job");
        }

        fetchJobs(currentPage);
        fetchStats();
      })
      .catch((error) => {
        console.error("Error:", error);
      });
  };

  // تعديل
  const handleEdit = (job) => {
    setEditingId(job.id);

    setNewJob({
      company: job.company,
      position: job.position,
      country: job.country,
      status: job.status,
      salary: job.salary ?? "",
    });

    window.scrollTo({
      top: 0,
      behavior: "smooth",
    });
  };

  // تنظيف الفورم
  const resetForm = () => {
    setNewJob({
      company: "",
      position: "",
      country: "",
      status: "Applied",
      salary: "",
    });

    setEditingId(null);
  };

  // Search
  const handleSearch = () => {
    setCurrentPage(0);
    fetchJobs(0, searchCompany, filterStatus);
  };

  // Filter
  const handleFilter = () => {
    setCurrentPage(0);
    fetchJobs(0, searchCompany, filterStatus);
  };

  // Show All
  const handleShowAll = () => {
    setSearchCompany("");
    setFilterStatus("");
    setCurrentPage(0);

    fetchJobs(0, "", "");
  };

  // الصفحة السابقة
  const handlePreviousPage = () => {
    if (currentPage > 0) {
      fetchJobs(currentPage - 1);
    }
  };

  // الصفحة التالية
  const handleNextPage = () => {
    if (currentPage < totalPages - 1) {
      fetchJobs(currentPage + 1);
    }
  };

  return (
    <div>
      <h1>Full-Stack AI Job Assistant</h1>

      {/* Statistics Dashboard */}
      <div className="stats-container">
        <div className="stat-card">
          <h3>Total Applications</h3>
          <p>{stats.total}</p>
        </div>

        <div className="stat-card">
          <h3>Applied</h3>
          <p>{stats.applied}</p>
        </div>

        <div className="stat-card">
          <h3>Interviews</h3>
          <p>{stats.interview}</p>
        </div>

        <div className="stat-card">
          <h3>Offers</h3>
          <p>{stats.offer}</p>
        </div>

        <div className="stat-card">
          <h3>Rejected</h3>
          <p>{stats.rejected}</p>
        </div>
      </div>

      <h2>
        {editingId !== null
          ? "Edit Job"
          : "Add New Job"}
      </h2>

      <form onSubmit={handleSubmit}>
        <div>
          <label>Company: </label>

          <input
            type="text"
            name="company"
            value={newJob.company}
            onChange={handleChange}
            required
          />
        </div>

        <br />

        <div>
          <label>Position: </label>

          <input
            type="text"
            name="position"
            value={newJob.position}
            onChange={handleChange}
            required
          />
        </div>

        <br />

        <div>
          <label>Country: </label>

          <input
            type="text"
            name="country"
            value={newJob.country}
            onChange={handleChange}
            required
          />
        </div>

        <br />

        <div>
          <label>Status: </label>

          <select
            name="status"
            value={newJob.status}
            onChange={handleChange}
          >
            <option value="Applied">
              Applied
            </option>

            <option value="Interview">
              Interview
            </option>

            <option value="Offer">
              Offer
            </option>

            <option value="Rejected">
              Rejected
            </option>
          </select>
        </div>

        <br />

        <div>
          <label>Salary: </label>

          <input
            type="number"
            name="salary"
            value={newJob.salary}
            onChange={handleChange}
          />
        </div>

        <br />

        <button type="submit">
          {editingId !== null
            ? "Update Job"
            : "Add Job"}
        </button>

        {editingId !== null && (
          <button
            type="button"
            onClick={resetForm}
          >
            Cancel
          </button>
        )}
      </form>

      <hr />

      <h2>Job Applications</h2>

      {/* Search */}
      <div>
        <input
          type="text"
          placeholder="Search by company..."
          value={searchCompany}
          onChange={(event) =>
            setSearchCompany(event.target.value)
          }
        />

        <button onClick={handleSearch}>
          Search
        </button>

        <button onClick={handleShowAll}>
          Show All
        </button>
      </div>

      <br />

      {/* Filter */}
      <div>
        <select
          value={filterStatus}
          onChange={(event) =>
            setFilterStatus(event.target.value)
          }
        >
          <option value="">
            All Statuses
          </option>

          <option value="Applied">
            Applied
          </option>

          <option value="Interview">
            Interview
          </option>

          <option value="Offer">
            Offer
          </option>

          <option value="Rejected">
            Rejected
          </option>
        </select>

        <button onClick={handleFilter}>
          Filter
        </button>
      </div>

      <br />

      {/* جدول الوظائف */}
      <table border="1">
        <thead>
          <tr>
            <th>Company</th>
            <th>Position</th>
            <th>Country</th>
            <th>Status</th>
            <th>Salary</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          {jobs.map((job) => (
            <tr key={job.id}>
              <td>{job.company}</td>
              <td>{job.position}</td>
              <td>{job.country}</td>
              <td>{job.status}</td>

              <td>
                {job.salary ?? "-"}
              </td>

              <td>
                <button
                  onClick={() =>
                    handleEdit(job)
                  }
                >
                  Edit
                </button>

                <button
                  onClick={() =>
                    handleDelete(job.id)
                  }
                >
                  Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      <br />

      {/* Pagination */}
      <div>
        <button
          onClick={handlePreviousPage}
          disabled={currentPage === 0}
        >
          Previous
        </button>

        <span>
          {" "}
          Page{" "}
          {totalPages === 0
            ? 0
            : currentPage + 1}{" "}
          of {totalPages}{" "}
        </span>

        <button
          onClick={handleNextPage}
          disabled={
            totalPages === 0 ||
            currentPage >= totalPages - 1
          }
        >
          Next
        </button>
      </div>
    </div>
  );
}

export default App;